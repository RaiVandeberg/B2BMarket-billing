package com.e_commerce.b2bmarket.billing.application.utility;

public interface Mapper {
    <T> T convert(Object o, Class<T> destinationClass);
}
