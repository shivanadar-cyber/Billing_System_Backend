package com.example.Billing.Service;

import com.example.Billing.Model.*;
import com.example.Billing.Repository.UserRepo;
import com.example.Billing.Role;
import com.example.Billing.dto.StaffRequestDTO;
import com.example.Billing.dto.StaffResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

public interface SearchService {
    List<Customer> searchCustomerByName(String customerName);

    Customer searchCustomerByMobile(String mobileNumber);

    // Product Search
    List<Product> searchProductByModel(String modelName);

    List<Product> searchProductByBrand(String brand);

    List<Product> searchProductByCategory(String categoryName);

    // Inventory Search
    Inventory searchInventoryBySerialNumber(String serialNumber);

    // Invoice Search
    Invoice searchInvoiceByInvoiceNumber(String invoiceNumber);


}
