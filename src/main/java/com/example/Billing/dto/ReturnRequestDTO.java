package com.example.Billing.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReturnRequestDTO {

    private String invoiceNumber;

    private Long invoiceItemId;

    private Long inventoryId;

    private String returnReason;

    private String remarks;
}
