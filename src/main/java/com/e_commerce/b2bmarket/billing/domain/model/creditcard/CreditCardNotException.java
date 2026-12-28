package com.e_commerce.b2bmarket.billing.domain.model.creditcard;

import com.e_commerce.b2bmarket.billing.domain.model.DomainEntityNotFoundException;

public class CreditCardNotException extends DomainEntityNotFoundException {
    public CreditCardNotException() {
    }

    public CreditCardNotException(Throwable cause) {
        super(cause);
    }

    public CreditCardNotException(String message, Throwable cause) {
        super(message, cause);
    }

    public CreditCardNotException(String message) {
        super(message);
    }
}
