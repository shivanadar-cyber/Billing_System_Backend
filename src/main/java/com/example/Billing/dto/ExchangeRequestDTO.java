package com.example.Billing.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExchangeRequestDTO {

    // Return record
    private Long returnId;

    // New product selected for exchange
    private Long newInventoryId;

    // Remarks
    private String remarks;
}