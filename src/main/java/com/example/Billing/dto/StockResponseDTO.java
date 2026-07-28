package com.example.Billing.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StockResponseDTO {

    private Long productId;

    private String brand;

    private String modelName;

    private String variant;

    private Integer availableStock;
}
