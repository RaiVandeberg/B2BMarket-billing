package com.e_commerce.b2bmarket.billing.infrastructure.creditcard.fastpay;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class FastpayCreditCardInput {
    private String tokenizedCard;
    private String customerCode;
}
