package com.example.Billing.Service;

import com.example.Billing.dto.InvoiceRequestDTO;
import com.example.Billing.dto.InvoiceResponseDTO;

import java.time.LocalDate;
import java.util.List;

public interface InvoiceService {
    InvoiceResponseDTO generateInvoice(InvoiceRequestDTO request);

    List<InvoiceResponseDTO> getAllInvoices();

    InvoiceResponseDTO getInvoiceByNumber(String invoiceNumber);

    List<InvoiceResponseDTO> getInvoicesByMobileNumber(String mobileNumber);

    List<InvoiceResponseDTO> searchInvoiceByDate(LocalDate purchaseDate);

    List<InvoiceResponseDTO> searchInvoiceBetweenDates(LocalDate startDate,
                                                       LocalDate endDate);
}
