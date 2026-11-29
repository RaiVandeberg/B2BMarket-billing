package com.e_commerce.b2bmarket.billing.domain.model.invoice;

import com.e_commerce.b2bmarket.billing.domain.model.DomainException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import static com.e_commerce.b2bmarket.billing.domain.model.invoice.InvoiceTestDataBuilder.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

class InvoiceTest {

    @Test
    void givenValidData_whenIssue_shouldCreateUnpaidInvoiceWithCorrectData() {
        UUID customerId = UUID.randomUUID();
        Payer payer = aPayer();
        LineItem item = aLineItem();
        LineItem itemAlt = aLineItemAlt();

        Invoice invoice = anInvoice()
                .orderId("ORDER-123")
                .customerId(customerId)
                .payer(payer)
                .items(item, itemAlt)
                .build();

        assertThat(invoice.getId()).isNotNull();
        assertThat(invoice.getOrderId()).isEqualTo("ORDER-123");
        assertThat(invoice.getCustomerId()).isEqualTo(customerId);
        assertThat(invoice.getPayer()).isEqualTo(payer);
        assertThat(invoice.getItems()).containsExactlyInAnyOrder(item, itemAlt);
        assertThat(invoice.getTotalAmount()).isEqualByComparingTo(new BigDecimal("350.00"));
        assertThat(invoice.getStatus()).isEqualTo(InvoiceStatus.UNPAID);
        assertThat(invoice.getIssuedAt()).isNotNull();
        assertThat(invoice.getExpiresAt()).isAfter(invoice.getIssuedAt());
    }

    @Test
    void givenIssuedInvoice_shouldNotBePaidCanceledOrConfigured() {
        Invoice invoice = anInvoice().build();

        assertThat(invoice.isUnpaid()).isTrue();
        assertThat(invoice.isPaid()).isFalse();
        assertThat(invoice.isCanceled()).isFalse();
        assertThat(invoice.getPaidAt()).isNull();
        assertThat(invoice.getCanceledAt()).isNull();
        assertThat(invoice.getCancelReason()).isNull();
        assertThat(invoice.getPaymentSettings()).isNull();
    }

    @Test
    void givenUnpaidInvoice_whenMarkAsPaid_shouldChangeStatusToPaidAndFillPaidAt() {
        Invoice invoice = anInvoice().build();

        invoice.markAsPaid();

        assertThat(invoice.getStatus()).isEqualTo(InvoiceStatus.PAID);
        assertThat(invoice.isPaid()).isTrue();
        assertThat(invoice.getPaidAt()).isNotNull();
    }

    @Test
    void givenUnpaidInvoice_whenCancel_shouldChangeStatusToCanceledAndRegisterReason() {
        Invoice invoice = anInvoice().build();

        invoice.cancel("Customer gave up");

        assertThat(invoice.getStatus()).isEqualTo(InvoiceStatus.CANCELED);
        assertThat(invoice.isCanceled()).isTrue();
        assertThat(invoice.getCanceledAt()).isNotNull();
        assertThat(invoice.getCancelReason()).isEqualTo("Customer gave up");
    }

    @Test
    void givenUnpaidInvoice_whenChangePaymentSettings_shouldUpdatePaymentSettings() {
        Invoice invoice = anInvoice().build();
        UUID creditCardId = UUID.randomUUID();

        invoice.changePaymentSettings(PaymentMethod.CREDIT_CARD, creditCardId);

        PaymentSettings paymentSettings = invoice.getPaymentSettings();
        assertThat(paymentSettings).isNotNull();
        assertThat(paymentSettings.getId()).isNotNull();
        assertThat(paymentSettings.getMethod()).isEqualTo(PaymentMethod.CREDIT_CARD);
        assertThat(paymentSettings.getCreditCardId()).isEqualTo(creditCardId);
        assertThat(paymentSettings.getGatewayCode()).isNull();
    }

    @Test
    void givenUnpaidInvoiceWithPaymentSettings_whenAssignPaymentGatewayCode_shouldAssignCode() {
        Invoice invoice = anInvoice()
                .paymentSettings(PaymentMethod.CREDIT_CARD, UUID.randomUUID())
                .build();

        invoice.assignPaymentGatewayCode("GATEWAY-123");

        assertThat(invoice.getPaymentSettings().getGatewayCode()).isEqualTo("GATEWAY-123");
    }

    @Test
    void givenEmptyItems_whenIssue_shouldThrowException() {
        InvoiceTestDataBuilder builder = anInvoice().items(new HashSet<>());

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(builder::build);
    }

    @Test
    void givenCanceledInvoice_whenMarkAsPaid_shouldThrowException() {
        Invoice invoice = anInvoice().status(InvoiceStatus.CANCELED).build();

        assertThatExceptionOfType(DomainException.class)
                .isThrownBy(invoice::markAsPaid);
    }

    @Test
    void givenCanceledInvoice_whenCancel_shouldThrowException() {
        Invoice invoice = anInvoice().status(InvoiceStatus.CANCELED).build();

        assertThatExceptionOfType(DomainException.class)
                .isThrownBy(() -> invoice.cancel("Another reason"));
    }

    @Test
    void givenPaidInvoice_whenChangePaymentSettings_shouldThrowException() {
        Invoice invoice = anInvoice().status(InvoiceStatus.PAID).build();

        assertThatExceptionOfType(DomainException.class)
                .isThrownBy(() -> invoice.changePaymentSettings(PaymentMethod.CREDIT_CARD, UUID.randomUUID()));
    }

    @Test
    void givenPaidInvoice_whenAssignPaymentGatewayCode_shouldThrowException() {
        Invoice invoice = anInvoice()
                .paymentSettings(PaymentMethod.CREDIT_CARD, UUID.randomUUID())
                .status(InvoiceStatus.PAID)
                .build();

        assertThatExceptionOfType(DomainException.class)
                .isThrownBy(() -> invoice.assignPaymentGatewayCode("GATEWAY-123"));
    }

    @Test
    void givenInvoice_whenModifyItems_shouldThrowUnsupportedOperationException() {
        Invoice invoice = anInvoice().build();
        Set<LineItem> items = invoice.getItems();

        assertThatExceptionOfType(UnsupportedOperationException.class)
                .isThrownBy(items::clear);
    }
}
