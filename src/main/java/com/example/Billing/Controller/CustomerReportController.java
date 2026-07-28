package com.example.Billing.Controller;

import com.example.Billing.Service.CustomerReportService;
import com.example.Billing.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/staff/customer-reports")
@RequiredArgsConstructor
public class CustomerReportController {

    private final CustomerReportService customerReportService;

    @GetMapping("/history/{customerId}")
    public CustomerPurchaseHistoryResponseDTO getCustomerPurchaseHistory(
            @PathVariable Long customerId) {

        return customerReportService.getCustomerPurchaseHistory(customerId);
    }
    @GetMapping("/top-customers")
    public List<TopCustomerResponseDTO> getTopCustomers() {

        return customerReportService.getTopCustomers();
    }
    @GetMapping("/purchase-summary")
    public List<CustomerPurchaseSummaryDTO> getCustomerPurchaseSummary() {

        return customerReportService.getCustomerPurchaseSummary();
    }
    @GetMapping("/returns/{customerId}")
    public List<CustomerReturnHistoryDTO> getCustomerReturnHistory(
            @PathVariable Long customerId) {

        return customerReportService.getCustomerReturnHistory(customerId);
    }
    @GetMapping("/exchanges/{customerId}")
    public List<CustomerExchangeHistoryDTO> getCustomerExchangeHistory(
            @PathVariable Long customerId) {

        return customerReportService.getCustomerExchangeHistory(customerId);
    }
}
