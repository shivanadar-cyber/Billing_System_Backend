package com.example.Billing.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceResponseDTO {

    private String invoiceNumber;

    private String customerName;

    private String mobileNumber;

    private String address;

    private LocalDate purchaseDate;

    private String paymentMode;

    private Long subTotal;

    private Long discount;

    private Long grandTotal;

    private String remarks;

    private List<InvoiceItemResponseDTO> items;

    private String message;
}
