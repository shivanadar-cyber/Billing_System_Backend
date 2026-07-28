package com.example.Billing.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardResponseDTO {

    private Long totalSales;

    private Long todaySales;

    private Long totalProducts;

    private Long availableStock;

    private Long soldProducts;

    private Long totalCustomers;

    private Long totalReturns;

    private Long todayReturns;

    private Long totalRefundAmount;

    private Long todayRefundAmount;
}
