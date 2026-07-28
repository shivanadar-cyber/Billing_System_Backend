package com.example.Billing.Service;

import com.example.Billing.Model.Invoice;
import com.example.Billing.Model.InvoiceItem;
import com.example.Billing.Repository.InvoiceItemRepo;
import com.example.Billing.Repository.InvoiceRepo;
import com.example.Billing.dto.BrandSalesReportDTO;
import com.example.Billing.dto.CategorySalesReportDTO;
import com.example.Billing.dto.InvoiceResponseDTO;
import com.example.Billing.dto.ProductSalesReportDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class SalesReportServiceImpl implements SalesReportService {

    private final InvoiceItemRepo invoiceItemRepo;
    private final InvoiceRepo invoiceRepo;

    @Override
    public List<ProductSalesReportDTO> getProductWiseSalesReport() {

        List<InvoiceItem> items = invoiceItemRepo.findAll();

        Map<Long, ProductSalesReportDTO> report = new LinkedHashMap<>();

        for (InvoiceItem item : items) {

            Long productId = item.getProduct().getProductId();

            ProductSalesReportDTO dto = report.get(productId);

            if (dto == null) {

                dto = ProductSalesReportDTO.builder()
                        .productId(productId)
                        .productName(item.getProduct().getModelName())
                        .brand(item.getProduct().getBrand())
                        .category(item.getProduct().getCategory().getName())
                        .totalQuantitySold(0L)
                        .totalSalesAmount(0L)
                        .build();

                report.put(productId, dto);
            }

            dto.setTotalQuantitySold(
                    dto.getTotalQuantitySold() + item.getQuantity());

            dto.setTotalSalesAmount(
                    dto.getTotalSalesAmount() + item.getTotal());
        }

        return new ArrayList<>(report.values());
    }
    @Override
    public List<BrandSalesReportDTO> getBrandWiseSalesReport() {

        List<InvoiceItem> items = invoiceItemRepo.findAll();

        Map<String, BrandSalesReportDTO> report = new LinkedHashMap<>();

        for (InvoiceItem item : items) {

            String brand = item.getProduct().getBrand();

            BrandSalesReportDTO dto = report.get(brand);

            if (dto == null) {

                dto = BrandSalesReportDTO.builder()
                        .brand(brand)
                        .totalQuantitySold(0L)
                        .totalSalesAmount(0L)
                        .build();

                report.put(brand, dto);
            }

            dto.setTotalQuantitySold(
                    dto.getTotalQuantitySold() + item.getQuantity());

            dto.setTotalSalesAmount(
                    dto.getTotalSalesAmount() + item.getTotal());
        }

        return new ArrayList<>(report.values());
    }
    @Override
    public List<CategorySalesReportDTO> getCategoryWiseSalesReport() {

        List<InvoiceItem> items = invoiceItemRepo.findAll();

        Map<String, CategorySalesReportDTO> report = new LinkedHashMap<>();

        for (InvoiceItem item : items) {

            String category = item.getProduct()
                    .getCategory()
                    .getName();

            CategorySalesReportDTO dto = report.get(category);

            if (dto == null) {

                dto = CategorySalesReportDTO.builder()
                        .category(category)
                        .totalQuantitySold(0L)
                        .totalSalesAmount(0L)
                        .build();

                report.put(category, dto);
            }

            dto.setTotalQuantitySold(
                    dto.getTotalQuantitySold() + item.getQuantity());

            dto.setTotalSalesAmount(
                    dto.getTotalSalesAmount() + item.getTotal());
        }

        return new ArrayList<>(report.values());
    }
    @Override
    public List<InvoiceResponseDTO> getSalesBetweenDates(LocalDate startDate,
                                                         LocalDate endDate) {

        List<Invoice> invoices =
                invoiceRepo.findByPurchaseDateBetween(startDate, endDate);

        return invoices.stream().map(invoice ->

                InvoiceResponseDTO.builder()
                        .invoiceNumber(invoice.getInvoiceNumber())
                        .customerName(invoice.getCustomer().getCustomerName())
                        .mobileNumber(invoice.getCustomer().getMobileNumber())
                        .purchaseDate(invoice.getPurchaseDate())
                        .paymentMode(String.valueOf(invoice.getPaymentMode()))
                        .subTotal(invoice.getSubTotal())
                        .discount(invoice.getDiscount())
                        .grandTotal(invoice.getGrandTotal())
                        .remarks(invoice.getRemarks())
                        .message("Invoice Found Successfully")
                        .build()

        ).toList();
    }
}
