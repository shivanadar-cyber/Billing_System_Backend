package com.example.Billing.dto;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BrandSalesReportDTO {
    private String brand;

    private Long totalQuantitySold;

    private Long totalSalesAmount;
}
