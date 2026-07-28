package com.example.Billing.Service;

import com.example.Billing.Model.Customer;
import com.example.Billing.Model.Invoice;
import com.example.Billing.Model.ReturnProduct;
import com.example.Billing.Repository.CustomerRepo;
import com.example.Billing.Repository.ExchangeRepo;
import com.example.Billing.Repository.InvoiceRepo;
import com.example.Billing.Repository.ReturnProductRepo;
import com.example.Billing.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.Billing.Model.Exchange;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerReportServiceImpl implements CustomerReportService {

    private final CustomerRepo customerRepo;
    private final InvoiceRepo invoiceRepo;
    private final ReturnProductRepo returnProductRepo;
    private final ExchangeRepo exchangeRepo;

    @Override
    public CustomerPurchaseHistoryResponseDTO getCustomerPurchaseHistory(Long customerId) {

        // Get Customer
        Customer customer = customerRepo.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer Not Found"));

        // Get Customer Invoices
        List<Invoice> invoices = invoiceRepo.findByCustomer_CustomerId(customerId);

        // Total Amount Spent
        Long totalAmountSpent = 0L;

        // Purchase History List
        List<PurchaseHistoryDTO> purchaseList = new ArrayList<>();

        for (Invoice invoice : invoices) {

            totalAmountSpent += invoice.getGrandTotal();

            PurchaseHistoryDTO purchase = PurchaseHistoryDTO.builder()
                    .invoiceNumber(invoice.getInvoiceNumber())
                    .purchaseDate(invoice.getPurchaseDate())
                    .grandTotal(invoice.getGrandTotal())
                    .paymentMode(invoice.getPaymentMode())
                    .build();

            purchaseList.add(purchase);
        }

        // Return Response
        return CustomerPurchaseHistoryResponseDTO.builder()
                .customerId(customer.getCustomerId())
                .customerName(customer.getCustomerName())
                .mobileNumber(customer.getMobileNumber())
                .totalInvoices(invoices.size())
                .totalAmountSpent(totalAmountSpent)
                .purchases(purchaseList)
                .build();
    }

    @Override
    public List<TopCustomerResponseDTO> getTopCustomers() {

        List<Customer> customers = customerRepo.findAll();

        List<TopCustomerResponseDTO> response = new ArrayList<>();

        for (Customer customer : customers) {

            List<Invoice> invoices =
                    invoiceRepo.findByCustomer_CustomerId(customer.getCustomerId());

            Long totalAmount = 0L;

            for (Invoice invoice : invoices) {
                totalAmount += invoice.getGrandTotal();
            }

            response.add(
                    TopCustomerResponseDTO.builder()
                            .customerId(customer.getCustomerId())
                            .customerName(customer.getCustomerName())
                            .mobileNumber(customer.getMobileNumber())
                            .totalInvoices(invoices.size())
                            .totalAmountSpent(totalAmount)
                            .build()
            );
        }

        response.sort((c1, c2) ->
                Long.compare(c2.getTotalAmountSpent(), c1.getTotalAmountSpent()));

        return response;
    }

    @Override
    public List<CustomerPurchaseSummaryDTO> getCustomerPurchaseSummary() {

        List<Customer> customers = customerRepo.findAll();

        List<CustomerPurchaseSummaryDTO> response = new ArrayList<>();

        for (Customer customer : customers) {

            List<Invoice> invoices =
                    invoiceRepo.findByCustomer_CustomerId(customer.getCustomerId());

            long totalInvoices = invoices.size();

            Long totalAmountSpent = 0L;

            for (Invoice invoice : invoices) {
                totalAmountSpent += invoice.getGrandTotal();
            }

            Double averageInvoiceValue = totalInvoices == 0
                    ? 0.0
                    : (double) totalAmountSpent / totalInvoices;

            Invoice firstInvoice =
                    invoiceRepo.findFirstByCustomer_CustomerIdOrderByPurchaseDateAsc(
                            customer.getCustomerId());

            Invoice lastInvoice =
                    invoiceRepo.findFirstByCustomer_CustomerIdOrderByPurchaseDateDesc(
                            customer.getCustomerId());

            CustomerPurchaseSummaryDTO dto =
                    CustomerPurchaseSummaryDTO.builder()
                            .customerId(customer.getCustomerId())
                            .customerName(customer.getCustomerName())
                            .mobileNumber(customer.getMobileNumber())
                            .totalInvoices((int) totalInvoices)
                            .totalAmountSpent(totalAmountSpent)
                            .averageInvoiceValue(averageInvoiceValue)
                            .firstPurchaseDate(
                                    firstInvoice != null
                                            ? firstInvoice.getPurchaseDate()
                                            : null)
                            .lastPurchaseDate(
                                    lastInvoice != null
                                            ? lastInvoice.getPurchaseDate()
                                            : null)
                            .build();

            response.add(dto);
        }
        return response;
    }

    @Override
    public List<CustomerReturnHistoryDTO> getCustomerReturnHistory(Long customerId) {

        List<ReturnProduct> returnProducts =
                returnProductRepo.findByInvoice_Customer_CustomerId(customerId);

        List<CustomerReturnHistoryDTO> response = new ArrayList<>();

        for (ReturnProduct returnProduct : returnProducts) {

            CustomerReturnHistoryDTO dto = CustomerReturnHistoryDTO.builder()
                    .returnId(returnProduct.getReturnId())
                    .invoiceNumber(returnProduct.getInvoice().getInvoiceNumber())
                    .customerName(returnProduct.getInvoice()
                            .getCustomer()
                            .getCustomerName())
                    .productName(returnProduct.getInventory()
                            .getProduct()
                            .getModelName())
                    .brand(returnProduct.getInventory()
                            .getProduct()
                            .getBrand())
                    .serialNumber(returnProduct.getInventory()
                            .getSerialNumber())
                    .returnDate(returnProduct.getReturnDate())
                    .returnReason(returnProduct.getReturnReason())
                    .refundAmount(returnProduct.getRefundAmount())
                    .refunded(returnProduct.getRefunded())
                    .remarks(returnProduct.getRemarks())
                    .build();

            response.add(dto);
        }

        return response;
    }
    @Override
    public List<CustomerExchangeHistoryDTO> getCustomerExchangeHistory(Long customerId) {

        List<Exchange> exchanges =
                exchangeRepo.findByReturnProduct_Invoice_Customer_CustomerId(customerId);

        List<CustomerExchangeHistoryDTO> response = new ArrayList<>();

        for (Exchange exchange : exchanges) {

            CustomerExchangeHistoryDTO dto = CustomerExchangeHistoryDTO.builder()
                    .exchangeId(exchange.getExchangeId())
                    .invoiceNumber(exchange.getReturnProduct()
                            .getInvoice()
                            .getInvoiceNumber())
                    .customerName(exchange.getReturnProduct()
                            .getInvoice()
                            .getCustomer()
                            .getCustomerName())
                    .oldProductName(exchange.getOldInventory()
                            .getProduct()
                            .getModelName())
                    .newProductName(exchange.getNewInventory()
                            .getProduct()
                            .getModelName())
                    .oldSerialNumber(exchange.getOldInventory()
                            .getSerialNumber())
                    .newSerialNumber(exchange.getNewInventory()
                            .getSerialNumber())
                    .exchangeDate(exchange.getExchangeDate())
                    .oldProductPrice(exchange.getOldProductPrice())
                    .newProductPrice(exchange.getNewProductPrice())
                    .priceDifference(exchange.getPriceDifference())
                    .status(exchange.getStatus())
                    .remarks(exchange.getRemarks())
                    .build();

            response.add(dto);
        }

        return response;
    }
}