package com.example.Billing.Service;

import com.example.Billing.InventoryStatus;
import com.example.Billing.dto.ReturnRequestDTO;
import com.example.Billing.dto.ReturnResponseDTO;
import com.example.Billing.Model.Inventory;
import com.example.Billing.Model.Invoice;
import com.example.Billing.Model.InvoiceItem;
import com.example.Billing.Model.ReturnProduct;
import com.example.Billing.Repository.InventryRepo;
import com.example.Billing.Repository.InvoiceItemRepo;
import com.example.Billing.Repository.InvoiceRepo;
import com.example.Billing.Repository.ReturnProductRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ReturnProductServiceImpl implements ReturnProductService {

    private final ReturnProductRepo returnProductRepo;
    private final InvoiceRepo invoiceRepo;
    private final InvoiceItemRepo invoiceItemRepo;
    private final InventryRepo inventoryRepo;

    @Override
    public ReturnResponseDTO returnProduct(ReturnRequestDTO request) {

        Inventory inventory = inventoryRepo.findById(request.getInventoryId())
                .orElseThrow(() -> new RuntimeException("Inventory Not Found"));

        Invoice invoice = invoiceRepo.findByInvoiceNumber(request.getInvoiceNumber())
                .orElseThrow(() -> new RuntimeException("Invoice Not Found"));

        // Dynamically match the invoice item belonging to this inventory unit
        InvoiceItem invoiceItem = invoice.getItems().stream()
                .filter(item -> item.getInventry().getInventoryId().equals(inventory.getInventoryId()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Invoice Item Not Found"));

        // Prevent duplicate return
        if (returnProductRepo.existsByInventory_InventoryId(inventory.getInventoryId())) {
            throw new RuntimeException("This product has already been returned.");
        }

        // Change inventory status back to AVAILABLE
        inventory.setStatus(InventoryStatus.valueOf("AVAILABLE"));
        inventoryRepo.save(inventory);

        ReturnProduct returnProduct = ReturnProduct.builder()
                .invoice(invoice)
                .invoiceItem(invoiceItem)
                .inventory(inventory)
                .returnDate(LocalDate.now())
                .returnReason(request.getReturnReason())
                .remarks(request.getRemarks())
                .refundAmount(invoiceItem.getTotal())
                .refunded(true)
                .build();

        ReturnProduct saved = returnProductRepo.save(returnProduct);

        return convertToResponse(saved);
    }

    @Override
    public ReturnResponseDTO getReturnById(Long returnId) {

        ReturnProduct returnProduct = returnProductRepo.findById(returnId)
                .orElseThrow(() -> new RuntimeException("Return Not Found"));

        return convertToResponse(returnProduct);
    }

    @Override
    public List<ReturnResponseDTO> getAllReturns() {

        return returnProductRepo.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ReturnResponseDTO> getReturnsByDate(String date) {

        LocalDate returnDate = LocalDate.parse(date);

        return returnProductRepo.findByReturnDate(returnDate)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ReturnResponseDTO> getReturnsBetweenDates(String startDate,
                                                          String endDate) {

        LocalDate start = LocalDate.parse(startDate);
        LocalDate end = LocalDate.parse(endDate);

        return returnProductRepo.findByReturnDateBetween(start, end)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    private ReturnResponseDTO convertToResponse(ReturnProduct returnProduct) {

        InvoiceItem item = returnProduct.getInvoiceItem();

        return ReturnResponseDTO.builder()
                .returnId(returnProduct.getReturnId())
                .invoiceNumber(returnProduct.getInvoice().getInvoiceNumber())
                .customerName(returnProduct.getInvoice().getCustomer().getCustomerName())
                .productName(item.getProductName())
                .brand(item.getBrand())
                .variant(item.getVariant())
                .serialNumber(returnProduct.getInventory().getSerialNumber())
                .returnDate(returnProduct.getReturnDate())
                .returnReason(returnProduct.getReturnReason())
                .remarks(returnProduct.getRemarks())
                .refundAmount(returnProduct.getRefundAmount())
                .refunded(returnProduct.getRefunded())
                .message("Product Returned Successfully")
                .build();
    }
}