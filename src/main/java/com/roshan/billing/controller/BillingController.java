package com.roshan.billing.controller;

import com.roshan.billing.dto.*;
import com.roshan.billing.service.BillingService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/invoices")
public class BillingController {

    private final BillingService service;

    public BillingController(BillingService service) {
        this.service = service;
    }

    @PostMapping
    public InvoiceResponse create(@Valid @RequestBody InvoiceRequest request) {
        return service.createInvoice(request);
    }

    @GetMapping
    public List<InvoiceResponse> getAll() {
        return service.getAllInvoices();
    }
}