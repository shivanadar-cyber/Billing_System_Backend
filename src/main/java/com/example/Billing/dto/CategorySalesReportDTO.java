package com.example.Billing.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategorySalesReportDTO {

    private String category;

    private Long totalQuantitySold;

    private Long totalSalesAmount;
}
