package com.example.Billing.Service;

import com.example.Billing.InventoryStatus;
import com.example.Billing.Repository.*;
import com.example.Billing.dto.DashboardResponseDTO;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class DashboardServiceImpl implements DashboardService{

    ProductRepo productRepo;
    CustomerRepo customerRepo;
    InventryRepo inventoryRepo;
    InvoiceRepo invoiceRepo;
    ReturnProductRepo returnProductRepo;

    public DashboardServiceImpl(
            InvoiceRepo invoiceRepo,
            ProductRepo productRepo,
            InventryRepo inventoryRepo,
            CustomerRepo customerRepo,
            ReturnProductRepo returnProductRepo) {

        this.invoiceRepo = invoiceRepo;
        this.productRepo = productRepo;
        this.inventoryRepo = inventoryRepo;
        this.customerRepo = customerRepo;
        this.returnProductRepo=returnProductRepo;
    }

    @Override
    public DashboardResponseDTO getDashboard() {

        // ==========================
        // Sales Analytics
        // ==========================

        Long totalSales = invoiceRepo.sumGrandTotalBy();
        if (totalSales == null) {
            totalSales = 0L;
        }

        Long todaySales = invoiceRepo.sumGrandTotalByPurchaseDate(LocalDate.now());
        if (todaySales == null) {
            todaySales = 0L;
        }

        // ==========================
        // Product Analytics
        // ==========================

        Long totalProducts = productRepo.count();

        Long availableStock = inventoryRepo.countByStatus(InventoryStatus.valueOf("AVAILABLE"));

        Long soldProducts = inventoryRepo.countByStatus(InventoryStatus.valueOf("SOLD"));

        Long totalCustomers = customerRepo.count();

        // ==========================
        // Return Analytics
        // ==========================

        Long totalReturns = returnProductRepo.countByReturnIdIsNotNull();

        Long todayReturns = returnProductRepo.countByReturnDate(LocalDate.now());

        Long totalRefundAmount = returnProductRepo.getTotalRefundAmount();
        if (totalRefundAmount == null) {
            totalRefundAmount = 0L;
        }

        Long todayRefundAmount = returnProductRepo.getTodayRefundAmount(LocalDate.now());
        if (todayRefundAmount == null) {
            todayRefundAmount = 0L;
        }

        // ==========================
        // Dashboard Response
        // ==========================

        return DashboardResponseDTO.builder()
                .totalSales(totalSales)
                .todaySales(todaySales)
                .totalProducts(totalProducts)
                .availableStock(availableStock)
                .soldProducts(soldProducts)
                .totalCustomers(totalCustomers)
                .totalReturns(totalReturns)
                .todayReturns(todayReturns)
                .totalRefundAmount(totalRefundAmount)
                .todayRefundAmount(todayRefundAmount)
                .build();
    }
}
