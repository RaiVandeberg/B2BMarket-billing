package com.e_commerce.b2bmarket.billing.infrastructure.payment.fastpay;

import com.e_commerce.b2bmarket.billing.domain.model.creditcard.CreditCard;
import com.e_commerce.b2bmarket.billing.domain.model.creditcard.CreditCardNotException;
import com.e_commerce.b2bmarket.billing.domain.model.creditcard.CreditCardRepository;
import com.e_commerce.b2bmarket.billing.domain.model.invoice.Address;
import com.e_commerce.b2bmarket.billing.domain.model.invoice.Payer;
import com.e_commerce.b2bmarket.billing.domain.model.invoice.payment.Payment;
import com.e_commerce.b2bmarket.billing.domain.model.invoice.payment.PaymentGatewayService;
import com.e_commerce.b2bmarket.billing.domain.model.invoice.payment.PaymentRequest;
import com.e_commerce.b2bmarket.billing.infrastructure.payment.B2BMarketPaymentProperties;
import com.e_commerce.b2bmarket.billing.presentation.BadGatewayException;
import com.e_commerce.b2bmarket.billing.presentation.GatewayTimeoutException;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;

import java.util.UUID;

@Service
@ConditionalOnProperty(name = "B2BMarket.integrations.payment.provider", havingValue = "FASTPAY")
@RequiredArgsConstructor
public class PaymentGatewayServiceFastpayImpl implements PaymentGatewayService {

    private final FastpayPaymentAPIClient fastpayPaymentAPIClient;
    private final CreditCardRepository creditCardRepository;
    private final B2BMarketPaymentProperties b2BMarketPaymentProperties;

    @Override
    public Payment capture(PaymentRequest request) {
        FastpayPaymentInput input = convertToInput(request);
        FastpayPaymentModel response;

        try {
            response = fastpayPaymentAPIClient.capture(input);
        } catch (ResourceAccessException e) {
            throw new GatewayTimeoutException("Fastpay API Timeout", e);
        } catch (HttpClientErrorException e) {
            throw new BadGatewayException("Fastpay API Bad Gateway", e);
        }

        return convertToPayment(response);
    }

    @Override
    public Payment findByCode(String gatewayCode) {
        FastpayPaymentModel response;
        try {
            response = fastpayPaymentAPIClient.findById(gatewayCode);
        } catch (ResourceAccessException e) {
            throw new GatewayTimeoutException("Fastpay API Timeout", e);
        } catch (HttpClientErrorException e) {
            throw new BadGatewayException("Fastpay API Bad Gateway", e);
        }

        return convertToPayment(response);
    }

    private FastpayPaymentInput convertToInput(PaymentRequest request) {
        Payer payer = request.getPayer();
        Address address = payer.getAddress();

        var builder = FastpayPaymentInput.builder()
                .totalAmount(request.getAmount())
                .referenceCode(request.getInvoiceId().toString())
                .fullName(payer.getFullName())
                .document(payer.getDocument())
                .phone(payer.getPhone())
                .zipCode(address.getZipCode())
                .addressLine1(address.getStreet() + ", " + address.getNumber())
                .addressLine2(address.getComplement())
                .replyToUrl(b2BMarketPaymentProperties.getFastpay().getWebhookUrl());

        switch (request.getMethod()) {
            case CREDIT_CARD -> {
                builder.method(FastpayPaymentMethod.CREDIT.name());
                CreditCard creditCard = creditCardRepository.findById(request.getCreditCardId())
                        .orElseThrow(() -> new CreditCardNotException());
                builder.creditCardId(creditCard.getGatewayCode());
            }
            case GATEWAY_BALANCE -> builder.method(FastpayPaymentMethod.GATEWAY_BALANCE.name());
        }

        return builder.build();
    }

    private Payment convertToPayment(FastpayPaymentModel response) {
        var builder = Payment.builder()
                .gatewayCode(response.getId())
                .invoiceId(UUID.fromString(response.getReferenceCode()));

        FastpayPaymentMethod fastpayPaymentMethod;

        try {
            fastpayPaymentMethod = FastpayPaymentMethod.valueOf(response.getMethod());
        } catch (Exception e) {
            throw new IllegalArgumentException("Unknown payment method: " + response.getMethod());
        }

        FastpayPaymentStatus fastpayPaymentStatus;
        try {
            fastpayPaymentStatus = FastpayPaymentStatus.valueOf(response.getStatus());
        } catch (Exception e) {
            throw new IllegalArgumentException("Unknown payment status: " + response.getStatus());
        }

        builder.method(FastpayEnumConverter.convert(fastpayPaymentMethod));
        builder.status(FastpayEnumConverter.convert(fastpayPaymentStatus));

        return builder.build();
    }
}
