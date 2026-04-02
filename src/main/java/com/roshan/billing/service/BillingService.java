package com.roshan.billing.service;

import com.roshan.billing.dto.*;
import com.roshan.billing.model.Invoice;
import com.roshan.billing.repository.InvoiceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

// Create Service (Business Logic)

@Service
public class BillingService {

    private final InvoiceRepository repository;

    public BillingService(InvoiceRepository repository) {
        this.repository = repository;
    }

    public InvoiceResponse createInvoice(InvoiceRequest request) {
        Invoice invoice = new Invoice();
        invoice.setCustomerName(request.getCustomerName());
        invoice.setAmount(request.getAmount());
        invoice.setStatus("CREATED");

        Invoice saved = repository.save(invoice);

        return new InvoiceResponse(
                saved.getId(),
                saved.getCustomerName(),
                saved.getAmount(),
                saved.getStatus()
        );
    }

    public List<InvoiceResponse> getAllInvoices() {
        return repository.findAll()
                .stream()
                .map(i -> new InvoiceResponse(
                        i.getId(),
                        i.getCustomerName(),
                        i.getAmount(),
                        i.getStatus()
                ))
                .collect(Collectors.toList());
    }
}
