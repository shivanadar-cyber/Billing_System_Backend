package com.example.Billing.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerReturnHistoryDTO {

    private Long returnId;

    private String invoiceNumber;

    private String customerName;

    private String productName;

    private String brand;

    private String serialNumber;

    private LocalDate returnDate;

    private String returnReason;

    private Long refundAmount;

    private Boolean refunded;

    private String remarks;
}
