package com.e_commerce.b2bmarket.billing.infrastructure.creditcard.fastpay;

import com.e_commerce.b2bmarket.billing.domain.model.creditcard.CreditCardProviderService;
import com.e_commerce.b2bmarket.billing.domain.model.creditcard.LimitedCreditCard;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@ConditionalOnProperty(name = "B2BMarket.integrations.payment.provider", havingValue = "FASTPAY")
public class CreditCardProviderServiceFastpayImpl implements CreditCardProviderService {
    @Override
    public LimitedCreditCard register(UUID customerId, String tokenizedCard) {
        return null;
    }

    @Override
    public Optional<LimitedCreditCard> findById(String gatewayCode) {
        return getLimitedCreditCard();
    }

    private static Optional<LimitedCreditCard> getLimitedCreditCard() {
        return Optional.empty();
    }

    @Override
    public void delete(String gatewayCode) {

    }
}
