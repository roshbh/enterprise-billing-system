package com.roshan.billing.repository;

import com.roshan.billing.model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

// Creating Repository for DB Access

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {

}
