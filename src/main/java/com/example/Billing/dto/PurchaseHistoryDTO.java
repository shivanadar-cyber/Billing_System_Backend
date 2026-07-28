package com.example.Billing.dto;

import com.example.Billing.PaymentMode;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PurchaseHistoryDTO {

    private String invoiceNumber;

    private LocalDate purchaseDate;

    private Long grandTotal;

    private PaymentMode paymentMode;
}
