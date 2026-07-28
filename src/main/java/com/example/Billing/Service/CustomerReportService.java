package com.example.Billing.Service;

import com.example.Billing.dto.*;

import java.util.List;

public interface CustomerReportService {

    CustomerPurchaseHistoryResponseDTO getCustomerPurchaseHistory(Long customerId) ;

    List<TopCustomerResponseDTO> getTopCustomers();

    List<CustomerPurchaseSummaryDTO> getCustomerPurchaseSummary();

    List<CustomerReturnHistoryDTO> getCustomerReturnHistory(Long customerId);

    List<CustomerExchangeHistoryDTO> getCustomerExchangeHistory(Long customerId);
}
