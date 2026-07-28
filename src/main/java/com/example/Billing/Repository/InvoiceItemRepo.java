package com.example.Billing.Repository;

import com.example.Billing.Model.InvoiceItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceItemRepo extends JpaRepository<InvoiceItem,Long> {
}
