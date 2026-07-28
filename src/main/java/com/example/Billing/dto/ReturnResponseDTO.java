package com.example.Billing.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReturnResponseDTO {

    private Long returnId;

    private String invoiceNumber;

    private String customerName;

    private String productName;

    private String brand;

    private String variant;

    private String serialNumber;

    private LocalDate returnDate;

    private String returnReason;

    private String remarks;

    private Long refundAmount;

    private Boolean refunded;

    private String message;

}
