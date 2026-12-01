package com.e_commerce.b2bmarket.billing.infrastructure.persistence.invoice;

import com.e_commerce.b2bmarket.billing.application.invoice.query.InvoiceOutput;
import com.e_commerce.b2bmarket.billing.application.invoice.query.InvoiceQueryService;
import com.e_commerce.b2bmarket.billing.application.utility.Mapper;
import com.e_commerce.b2bmarket.billing.domain.model.invoice.Invoice;
import com.e_commerce.b2bmarket.billing.domain.model.invoice.InvoiceNotFoundException;
import com.e_commerce.b2bmarket.billing.domain.model.invoice.InvoiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class InvoiceQueryServiceImpl implements InvoiceQueryService {

    private final InvoiceRepository invoiceRepository;
    private final Mapper mapper;

    @Override
    public InvoiceOutput findByOrderId(String orderId) {
        Invoice invoice = invoiceRepository.findByOrderId(orderId).orElseThrow(() -> new InvoiceNotFoundException());
        return mapper.convert(invoice, InvoiceOutput.class);
    }
}
