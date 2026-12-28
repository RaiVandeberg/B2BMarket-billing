package com.e_commerce.b2bmarket.billing.infrastructure.payment.fastpay;

public enum FastpayPaymentStatus {
    PENDING,
    PROCESSING,
    FAILED,
    PAID,
    CANCELED,
    REFUNDED
}
