package com.roshan.billing.dto;

// Create DTO (Response)

public class InvoiceResponse {

    private Long id;
    private String customerName;
    private Double amount;
    private String status;

    public InvoiceResponse(Long id, String customerName, Double amount, String status) {
        this.id = id;
        this.customerName = customerName;
        this.amount = amount;
        this.status = status;
    }

    public Long getId() { return id; }
    public String getCustomerName() { return customerName; }
    public Double getAmount() { return amount; }
    public String getStatus() { return status; }
}
