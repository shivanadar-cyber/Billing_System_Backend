package com.example.Billing.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductSalesReportDTO {

    private Long productId;

    private String productName;

    private String brand;

    private String category;

    private Long totalQuantitySold;

    private Long totalSalesAmount;
}
