package com.roshan.billing.dto;

// Create DTO (Request)

import jakarta.validation.constraints.*;

public class InvoiceRequest {

    @NotBlank(message = "Customer name is required")
    private String customerName;

    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be positive")
    private Double amount;

    public String getCustomerName() { return customerName; }
    public Double getAmount() { return amount; }

    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public void setAmount(Double amount) { this.amount = amount; }
}
