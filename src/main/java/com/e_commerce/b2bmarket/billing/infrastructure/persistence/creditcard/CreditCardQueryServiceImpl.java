package com.e_commerce.b2bmarket.billing.infrastructure.persistence.creditcard;

import com.e_commerce.b2bmarket.billing.application.creditcard.query.CreditCardOutput;
import com.e_commerce.b2bmarket.billing.application.creditcard.query.CreditCardQueryService;
import com.e_commerce.b2bmarket.billing.application.utility.Mapper;
import com.e_commerce.b2bmarket.billing.domain.model.creditcard.CreditCardNotException;
import com.e_commerce.b2bmarket.billing.domain.model.creditcard.CreditCardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CreditCardQueryServiceImpl implements CreditCardQueryService {

    private final CreditCardRepository creditCardRepository;
    private final Mapper mapper;

    @Override
    public CreditCardOutput findOne(UUID customerId, UUID creditCardId) {
        return creditCardRepository.findByCustomerIdAndId(customerId, creditCardId)
                .map(c-> mapper.convert(c, CreditCardOutput.class))
                .orElseThrow(()-> new CreditCardNotException());
    }

    @Override
    public List<CreditCardOutput> findByCustomer(UUID customerId) {
        return creditCardRepository.findAllByCustomerId(customerId)
                .stream().map(c-> mapper.convert(c, CreditCardOutput.class))
                .toList();
    }
}
