package com.example.Billing.Service;

import com.example.Billing.ExchangeStatus;
import com.example.Billing.InventoryStatus;
import com.example.Billing.Model.Exchange;
import com.example.Billing.Model.Inventory;
import com.example.Billing.Model.Invoice;
import com.example.Billing.Model.ReturnProduct;
import com.example.Billing.Repository.ExchangeRepo;
import com.example.Billing.Repository.InventryRepo;
import com.example.Billing.Repository.InvoiceRepo;
import com.example.Billing.Repository.ReturnProductRepo;
import com.example.Billing.dto.ExchangeRequestDTO;
import com.example.Billing.dto.ExchangeResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExchangeServiceImpl implements ExchangeService{


    private final ExchangeRepo exchangeRepo;
    private final ReturnProductRepo returnProductRepo;
    private final InventryRepo inventoryRepo;
    private final InvoiceRepo invoiceRepo;

    @Override
    @Transactional
    public ExchangeResponseDTO exchangeProduct(ExchangeRequestDTO request) {

        System.out.println("Return ID       : " + request.getReturnId());
        System.out.println("New Inventory ID: " + request.getNewInventoryId());

        // ==========================================
        // Get Return Record
        // ==========================================
        ReturnProduct returnProduct = returnProductRepo.findById(request.getReturnId())
                .orElseThrow(() -> new RuntimeException("Return Record Not Found"));

        // ==========================================
        // Get Old Inventory from Return Record
        // ==========================================
        Inventory oldInventory = returnProduct.getInventory();

        if (oldInventory == null) {
            throw new RuntimeException("Old Inventory Not Found in Return Record");
        }

        // ==========================================
        // Get New Inventory
        // ==========================================
        Inventory newInventory = inventoryRepo.findById(request.getNewInventoryId())
                .orElseThrow(() -> new RuntimeException("New Inventory Not Found"));

        // ==========================================
        // Validate New Inventory
        // ==========================================
        if (newInventory.getStatus() != InventoryStatus.AVAILABLE) {
            throw new RuntimeException("Selected Product is not Available");
        }

        // Prevent exchanging with the same inventory
        if (oldInventory.getInventoryId().equals(newInventory.getInventoryId())) {
            throw new RuntimeException("Old and New Inventory cannot be the same");
        }

        // ==========================================
        // Calculate Prices
        // ==========================================
        Long oldPrice = oldInventory.getProduct().getSellingPrice();
        Long newPrice = newInventory.getProduct().getSellingPrice();

        Long difference = newPrice - oldPrice;

        // ==========================================
        // Determine Exchange Status
        // ==========================================
        ExchangeStatus status;

        if (difference == 0) {
            status = ExchangeStatus.REPLACED;
        } else if (difference > 0) {
            status = ExchangeStatus.UPGRADED;
        } else {
            status = ExchangeStatus.EXCHANGED;
        }

        // ==========================================
        // Update Inventory Status
        // ==========================================
        oldInventory.setStatus(InventoryStatus.RETURNED);

        newInventory.setStatus(InventoryStatus.SOLD);

        inventoryRepo.save(oldInventory);
        inventoryRepo.save(newInventory);

        // ==========================================
        // Save Exchange
        // ==========================================
        Exchange exchange = Exchange.builder()
                .returnProduct(returnProduct)
                .oldInventory(oldInventory)
                .newInventory(newInventory)
                .exchangeDate(LocalDate.now())
                .oldProductPrice(oldPrice)
                .newProductPrice(newPrice)
                .priceDifference(difference)
                .remarks(request.getRemarks())
                .status(status)
                .build();

        exchange = exchangeRepo.save(exchange);

        // ==========================================
        // Return Response
        // ==========================================
        return ExchangeResponseDTO.builder()
                .exchangeId(exchange.getExchangeId())
                .customerName(returnProduct.getInvoice().getCustomer().getCustomerName())
                .oldProductName(oldInventory.getProduct().getModelName())
                .newProductName(newInventory.getProduct().getModelName())
                .oldSerialNumber(oldInventory.getSerialNumber())
                .newSerialNumber(newInventory.getSerialNumber())
                .exchangeDate(exchange.getExchangeDate())
                .oldProductPrice(oldPrice)
                .newProductPrice(newPrice)
                .priceDifference(difference)
                .status(exchange.getStatus())
                .remarks(exchange.getRemarks())
                .message("Product exchanged successfully.")
                .build();
    }
    @Override
    public List<ExchangeResponseDTO> getAllExchanges() {

        return exchangeRepo.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }
    @Override
    public ExchangeResponseDTO getExchangeById(Long exchangeId) {

        Exchange exchange = exchangeRepo.findById(exchangeId)
                .orElseThrow(() ->
                        new RuntimeException("Exchange Not Found"));

        return convertToResponse(exchange);
    }
    @Override
    public List<ExchangeResponseDTO> getExchangeByDate(LocalDate exchangeDate) {

        return exchangeRepo.findByExchangeDate(exchangeDate)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }
    @Override
    public List<ExchangeResponseDTO> getExchangeBetweenDates(
            LocalDate startDate,
            LocalDate endDate) {

        return exchangeRepo.findByExchangeDateBetween(startDate, endDate)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }
    private ExchangeResponseDTO convertToResponse(Exchange exchange) {

        ExchangeResponseDTO response = new ExchangeResponseDTO();

        response.setExchangeId(exchange.getExchangeId());

        response.setInvoiceNumber(
                exchange.getReturnProduct()
                        .getInvoice()
                        .getInvoiceNumber());

        response.setCustomerName(
                exchange.getReturnProduct()
                        .getInvoice()
                        .getCustomer()
                        .getCustomerName());

        response.setOldProductName(
                exchange.getOldInventory()
                        .getProduct()
                        .getModelName());

        response.setNewProductName(
                exchange.getNewInventory()
                        .getProduct()
                        .getModelName());

        response.setOldSerialNumber(
                exchange.getOldInventory()
                        .getSerialNumber());

        response.setNewSerialNumber(
                exchange.getNewInventory()
                        .getSerialNumber());

        response.setExchangeDate(exchange.getExchangeDate());

        response.setOldProductPrice(exchange.getOldProductPrice());

        response.setNewProductPrice(exchange.getNewProductPrice());

        response.setPriceDifference(exchange.getPriceDifference());

        response.setStatus(exchange.getStatus());

        response.setRemarks(exchange.getRemarks());

        response.setMessage("Exchange Found Successfully");

        return response;
    }
}
