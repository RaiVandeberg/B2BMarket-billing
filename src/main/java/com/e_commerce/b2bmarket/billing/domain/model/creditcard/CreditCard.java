package com.e_commerce.b2bmarket.billing.domain.model.creditcard;

import com.e_commerce.b2bmarket.billing.domain.model.IdGenerator;
import lombok.*;

import java.time.OffsetDateTime;
import java.time.OffsetTime;
import java.util.UUID;
@Setter(AccessLevel.PRIVATE)
@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PROTECTED)
public class CreditCard {
    @EqualsAndHashCode.Include
    private UUID id;
    private OffsetDateTime createdAt;
    private UUID customerId;
    private String lastNumber;
    private String brand;
    private Integer expMonth;
    private Integer expYear;

    @Setter(AccessLevel.PUBLIC)
    private String gatewayCode;

    public static CreditCard brandNew(UUID customerId,
                                      String lastNumber,
                                      String brand,
                                      Integer expMonth,
                                      Integer expYear,
                                      String gatewayCreditCardCode) {
        return new CreditCard(
                IdGenerator.generateTimeBasedUUID(),
                OffsetDateTime.now(),
                customerId,
                lastNumber,
                brand,
                expMonth,
                expYear,
                gatewayCreditCardCode
        );

    }
}
