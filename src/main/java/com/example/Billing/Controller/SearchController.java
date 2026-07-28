package com.example.Billing.Controller;

import com.example.Billing.Model.Customer;
import com.example.Billing.Model.Inventory;
import com.example.Billing.Model.Invoice;
import com.example.Billing.Model.Product;
import com.example.Billing.Service.SearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/staff/search")
@RequiredArgsConstructor
public class SearchController {

    private final SearchService searchService;

    @GetMapping("/customers/name/{customerName}")
    public List<Customer> searchCustomerByName(
            @PathVariable String customerName) {

        return searchService.searchCustomerByName(customerName);
    }

    @GetMapping("/customers/mobile/{mobileNumber}")
    public Customer searchCustomerByMobile(
            @PathVariable String mobileNumber) {

        return searchService.searchCustomerByMobile(mobileNumber);
    }

    @GetMapping("/products/model/{modelName}")
    public List<Product> searchProductByModel(
            @PathVariable String modelName) {

        return searchService.searchProductByModel(modelName);
    }

    @GetMapping("/products/brand/{brand}")
    public List<Product> searchProductByBrand(
            @PathVariable String brand) {

        return searchService.searchProductByBrand(brand);
    }

    @GetMapping("/products/category/{categoryName}")
    public List<Product> searchProductByCategory(
            @PathVariable String categoryName) {

        return searchService.searchProductByCategory(categoryName);
    }

    @GetMapping("/inventory/{serialNumber}")
    public Inventory searchInventoryBySerialNumber(
            @PathVariable String serialNumber) {

        return searchService.searchInventoryBySerialNumber(serialNumber);
    }

    @GetMapping("/invoice/{invoiceNumber}")
    public Invoice searchInvoiceByInvoiceNumber(
            @PathVariable String invoiceNumber) {

        return searchService.searchInvoiceByInvoiceNumber(invoiceNumber);
    }
}
