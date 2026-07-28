package com.example.Billing.Service;

import com.example.Billing.dto.BrandSalesReportDTO;
import com.example.Billing.dto.CategorySalesReportDTO;
import com.example.Billing.dto.InvoiceResponseDTO;
import com.example.Billing.dto.ProductSalesReportDTO;

import java.time.LocalDate;
import java.util.List;

public interface SalesReportService {

    List<ProductSalesReportDTO> getProductWiseSalesReport();

    List<BrandSalesReportDTO> getBrandWiseSalesReport();

    List<CategorySalesReportDTO> getCategoryWiseSalesReport();

    List<InvoiceResponseDTO> getSalesBetweenDates(LocalDate startDate,
                                                  LocalDate endDate);
}
