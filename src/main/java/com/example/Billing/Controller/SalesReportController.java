package com.example.Billing.Controller;

import com.example.Billing.Service.SalesReportService;
import com.example.Billing.dto.BrandSalesReportDTO;
import com.example.Billing.dto.CategorySalesReportDTO;
import com.example.Billing.dto.InvoiceResponseDTO;
import com.example.Billing.dto.ProductSalesReportDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/admin/sales-reports")
@RequiredArgsConstructor
public class SalesReportController {

    private final SalesReportService salesReportService;

    @GetMapping("/product-wise-sales")
    public List<ProductSalesReportDTO> getProductWiseSalesReport() {

        return salesReportService.getProductWiseSalesReport();
    }
    @GetMapping("/brand-wise-sales")
    public List<BrandSalesReportDTO> getBrandWiseSalesReport() {

        return salesReportService.getBrandWiseSalesReport();
    }
    @GetMapping("/category-wise-sales")
    public List<CategorySalesReportDTO> getCategoryWiseSalesReport() {

        return salesReportService.getCategoryWiseSalesReport();
    }
    @GetMapping("/between-dates")
    public List<InvoiceResponseDTO> getSalesBetweenDates(

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate startDate,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate endDate) {

        return salesReportService.getSalesBetweenDates(startDate, endDate);
    }
}