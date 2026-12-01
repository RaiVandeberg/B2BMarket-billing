package com.e_commerce.b2bmarket.billing.application.invoice.query;

import com.e_commerce.b2bmarket.billing.domain.model.invoice.PaymentMethod;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentSettingsOutput {
    private UUID id;
    private UUID creditCardId;
    private PaymentMethod method;
}
