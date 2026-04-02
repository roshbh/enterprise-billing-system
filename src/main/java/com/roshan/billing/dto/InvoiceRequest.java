package com.roshan.billing.dto;

// Create DTO (Request)

public class InvoiceRequest {

    private String customerName;
    private Double amount;

    public String getCustomerName() { return customerName; }
    public Double getAmount() { return amount; }

    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public void setAmount(Double amount) { this.amount = amount; }
}
