package com.example.Billing.Service;

public interface PdfService {
    byte[] generateInvoicePdf(String invoiceNumber);
}
