package com.example.Billing.dto;

import com.example.Billing.InventoryStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryResponseDTO {

    private Long inventoryId;
    private String serialNumber;
    private InventoryStatus status;
    private LocalDate purchaseDate;
}
