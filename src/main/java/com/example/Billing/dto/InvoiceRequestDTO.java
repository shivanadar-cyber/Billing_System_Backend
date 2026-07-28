package com.example.Billing.dto;

import com.example.Billing.PaymentMode;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InvoiceRequestDTO {

    private Long customerId;

    private LocalDate purchaseDate;

    private Long discount;

    private PaymentMode paymentMode;

    private String remarks;

    private List<InvoiceItemRequestDTO> items;
}
