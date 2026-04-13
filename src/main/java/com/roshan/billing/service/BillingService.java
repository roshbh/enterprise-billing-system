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

    public BillingService(InvoiceRepository repository, KafkaProducerService kafkaProducerService) {
        this.repository = repository;
        this.kafkaProducerService = kafkaProducerService;
    }

    public InvoiceResponse createInvoice(InvoiceRequest request) {
        Invoice invoice = new Invoice();
        invoice.setCustomerName(request.getCustomerName());
        invoice.setAmount(request.getAmount());
        invoice.setStatus("CREATED");
        Invoice saved = repository.save(invoice);
        kafkaProducerService.sendMessage("Invoice created for " + invoice.getCustomerName());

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

    // Create Producer from kafkaProducerService and calling Producer from Billing Service
    private final KafkaProducerService kafkaProducerService;
}
