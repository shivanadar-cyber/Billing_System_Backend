package com.example.Billing.Service;

import com.example.Billing.Model.Customer;
import com.example.Billing.Model.Inventory;
import com.example.Billing.Model.Invoice;
import com.example.Billing.Model.Product;
import com.example.Billing.Repository.CustomerRepo;
import com.example.Billing.Repository.InventryRepo;
import com.example.Billing.Repository.InvoiceRepo;
import com.example.Billing.Repository.ProductRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SearchServiceImpl implements SearchService {

    private final CustomerRepo customerRepo;
    private final ProductRepo productRepo;
    private final InventryRepo inventryRepo;
    private final InvoiceRepo invoiceRepo;

    // ================= CUSTOMER =================

    @Override
    public List<Customer> searchCustomerByName(String customerName) {
        return customerRepo.findByCustomerNameContainingIgnoreCase(customerName);
    }

    @Override
    public Customer searchCustomerByMobile(String mobileNumber) {
        return customerRepo.findByMobileNumber(mobileNumber)
                .orElseThrow(() -> new RuntimeException("Customer Not Found"));
    }

    // ================= PRODUCT =================

    @Override
    public List<Product> searchProductByModel(String modelName) {
        return productRepo.findByModelNameContainingIgnoreCase(modelName);
    }

    @Override
    public List<Product> searchProductByBrand(String brand) {
        return productRepo.findByBrandContainingIgnoreCase(brand);
    }

    @Override
    public List<Product> searchProductByCategory(String categoryName) {
        return productRepo.findByCategory_NameContainingIgnoreCase(categoryName);
    }

    // ================= INVENTORY =================

    @Override
    public Inventory searchInventoryBySerialNumber(String serialNumber) {
        return inventryRepo.findBySerialNumber(serialNumber)
                .orElseThrow(() -> new RuntimeException("Inventory Not Found"));
    }

    // ================= INVOICE =================

    @Override
    public Invoice searchInvoiceByInvoiceNumber(String invoiceNumber) {
        return invoiceRepo.findByInvoiceNumber(invoiceNumber)
                .orElseThrow(() -> new RuntimeException("Invoice Not Found"));
    }
}
