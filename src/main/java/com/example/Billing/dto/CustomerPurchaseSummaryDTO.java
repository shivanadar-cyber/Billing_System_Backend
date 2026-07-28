package com.example.Billing.dto;


import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerPurchaseSummaryDTO {

    private Long customerId;

    private String customerName;

    private String mobileNumber;

    private Integer totalInvoices;

    private Long totalAmountSpent;

    private Double averageInvoiceValue;

    private LocalDate firstPurchaseDate;

    private LocalDate lastPurchaseDate;
}
