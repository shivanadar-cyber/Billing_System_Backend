package com.example.Billing.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TopCustomerResponseDTO {

    private Long customerId;

    private String customerName;

    private String mobileNumber;

    private Integer totalInvoices;

    private Long totalAmountSpent;
}
