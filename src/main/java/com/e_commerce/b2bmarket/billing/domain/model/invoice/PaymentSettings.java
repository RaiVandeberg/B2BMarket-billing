package com.e_commerce.b2bmarket.billing.domain.model.invoice;

import com.e_commerce.b2bmarket.billing.domain.model.DomainException;
import com.e_commerce.b2bmarket.billing.domain.model.IdGenerator;
import lombok.*;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;
import java.util.UUID;

@Setter(AccessLevel.PRIVATE)
@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PROTECTED)
public class PaymentSettings {

    @EqualsAndHashCode.Include
    private UUID id;
    private UUID creditCardId;
    private String gatewayCode;
    private PaymentMethod method;

    public static PaymentSettings brandNew(PaymentMethod method, UUID creditCardId) {
        Objects.requireNonNull(method);
        if (method.equals(PaymentMethod.CREDIT_CARD)){
            Objects.requireNonNull(creditCardId);
        }
        return new PaymentSettings(
                IdGenerator.generateTimeBasedUUID(),
                creditCardId,
                null,
                method
        );
    }

    void assignGatewayCode(String gatewayCode) {
        if(StringUtils.isBlank(gatewayCode)){
            throw new IllegalArgumentException("Gateway code cannot be empty");
        }
        if (this.getGatewayCode() != null){
            throw new DomainException("Gateway code already assigned");
        }
       setGatewayCode(gatewayCode);
    }
}
