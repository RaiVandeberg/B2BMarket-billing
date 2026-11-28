package com.e_commerce.b2bmarket.billing.domain.model.invoice;

import lombok.*;

@Getter
@Setter(AccessLevel.PRIVATE)
@EqualsAndHashCode
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Address {
    private String street;
    private String city;
    private String number;
    private String state;
    private String neighborhood;
    private String zipCode;
}
