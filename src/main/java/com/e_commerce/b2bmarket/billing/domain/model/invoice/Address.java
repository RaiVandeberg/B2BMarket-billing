package com.e_commerce.b2bmarket.billing.domain.model.invoice;

import com.e_commerce.b2bmarket.billing.domain.model.FieldValidations;
import jakarta.persistence.Embeddable;
import lombok.*;

@Getter
@Setter(AccessLevel.PRIVATE)
@EqualsAndHashCode
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Embeddable
public class Address {
    private String street;
    private String city;
    private String number;
    private String state;
    private String complement;
    private String neighborhood;
    private String zipCode;

    @Builder
    public Address(String street, String city, String number, String state, String complement ,String neighborhood, String zipCode) {

        FieldValidations.requiresNonBlank(street);
        FieldValidations.requiresNonBlank(city);
        FieldValidations.requiresNonBlank(number);
        FieldValidations.requiresNonBlank(state);
        FieldValidations.requiresNonBlank(neighborhood);
        FieldValidations.requiresNonBlank(zipCode);

        this.street = street;
        this.city = city;
        this.number = number;
        this.state = state;
        this.complement = complement;
        this.neighborhood = neighborhood;
        this.zipCode = zipCode;
    }
}
