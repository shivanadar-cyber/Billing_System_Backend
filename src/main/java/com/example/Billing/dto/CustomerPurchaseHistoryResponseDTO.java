package com.example.Billing.dto;

import com.example.Billing.PaymentMode;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerPurchaseHistoryResponseDTO {

    private Long customerId;
    private String customerName;
    private String mobileNumber;

    private Integer totalInvoices;
    private Long totalAmountSpent;

    private List<PurchaseHistoryDTO> purchases;
}
