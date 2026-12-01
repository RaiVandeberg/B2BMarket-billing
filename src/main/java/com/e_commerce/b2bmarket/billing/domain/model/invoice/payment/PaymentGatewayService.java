package com.e_commerce.b2bmarket.billing.domain.model.invoice.payment;

import com.e_commerce.b2bmarket.billing.domain.model.invoice.PaymentSettings;

public interface PaymentGatewayService {
    Payment capture(PaymentRequest request);
    Payment findByCode(String gatewayCode);
}
