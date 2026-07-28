package com.example.Billing.Service;

import com.example.Billing.InventoryStatus;
import com.example.Billing.Model.*;
import com.example.Billing.Repository.CustomerRepo;
import com.example.Billing.Repository.InventryRepo;
import com.example.Billing.Repository.InvoiceItemRepo;
import com.example.Billing.Repository.InvoiceRepo;
import com.example.Billing.dto.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class InvoiceServiceImpl implements InvoiceService {

    InvoiceRepo invoiceRepo;
    InvoiceItemRepo itemRepo;
    CustomerRepo customerRepo;
    InventryRepo inventryRepo;

    public InvoiceServiceImpl(InvoiceRepo invoiceRepo,
                              InvoiceItemRepo itemRepo,
                              CustomerRepo customerRepo,
                              InventryRepo inventryRepo) {

        this.invoiceRepo = invoiceRepo;
        this.itemRepo = itemRepo;
        this.customerRepo = customerRepo;
        this.inventryRepo = inventryRepo;
    }

    @Override
    @Transactional
    public InvoiceResponseDTO generateInvoice(InvoiceRequestDTO request) {

        Customer customer = customerRepo.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Invoice invoice = new Invoice();

        invoice.setInvoiceNumber(generateInvoiceNumber());
        invoice.setCustomer(customer);
        invoice.setPurchaseDate(request.getPurchaseDate());
        invoice.setPaymentMode(request.getPaymentMode());
        invoice.setRemarks(request.getRemarks());

        Long discount = request.getDiscount() == null ? 0L : request.getDiscount();
        invoice.setDiscount(discount);

        long subtotal = 0L;

        List<InvoiceItem> invoiceItems = new ArrayList<>();

        for (InvoiceItemRequestDTO dto : request.getItems()) {

            Inventory inventory = inventryRepo.findById(dto.getInventoryId())
                    .orElseThrow(() -> new RuntimeException("Inventory not found"));

            if (inventory.getStatus() != InventoryStatus.AVAILABLE) {
                throw new RuntimeException(
                        "Product already sold : " + inventory.getSerialNumber());
            }

            Product product = inventory.getProduct();

            InvoiceItem item = new InvoiceItem();

            item.setInvoice(invoice);
            item.setInventry(inventory);
            item.setProduct(product);

            // Snapshot product details
            item.setProductName(product.getModelName());
            item.setBrand(product.getBrand());
            item.setVariant(product.getVariant());
            item.setSerialNumber(inventory.getSerialNumber());

            // Quantity (1 for serialized inventory)
            item.setQuantity(inventory.getQuantity());

            // Price
            item.setPrice(product.getSellingPrice());

            // Total
            long total = product.getSellingPrice() * inventory.getQuantity();
            item.setTotal(total);

            subtotal += total;

            // Copy Specifications
            List<InvoiceItemSpecification> invoiceSpecifications = new ArrayList<>();

            if (product.getSpecifications() != null) {

                for (ProductSpecification spec : product.getSpecifications()) {

                    InvoiceItemSpecification invoiceSpec =
                            new InvoiceItemSpecification();

                    invoiceSpec.setInvoiceItem(item);
                    invoiceSpec.setSpecificationName(spec.getSpecificationName());
                    invoiceSpec.setSpecificationValue(spec.getSpecificationValue());

                    invoiceSpecifications.add(invoiceSpec);
                }
            }

            item.setSpecifications(invoiceSpecifications);

            // Mark inventory sold
            inventory.setStatus(InventoryStatus.SOLD);
            inventryRepo.save(inventory);

            invoiceItems.add(item);
        }

        invoice.setItems(invoiceItems);
        invoice.setSubTotal(subtotal);
        invoice.setGrandTotal(subtotal - discount);

        Invoice savedInvoice = invoiceRepo.save(invoice);

        return InvoiceResponseDTO.builder()
                .invoiceNumber(savedInvoice.getInvoiceNumber())
                .customerName(customer.getCustomerName())
                .mobileNumber(customer.getMobileNumber())
                .address(customer.getAddress())
                .purchaseDate(savedInvoice.getPurchaseDate())
                .paymentMode(savedInvoice.getPaymentMode().name())
                .subTotal(savedInvoice.getSubTotal())
                .discount(savedInvoice.getDiscount())
                .grandTotal(savedInvoice.getGrandTotal())
                .remarks(savedInvoice.getRemarks())
                .message("Invoice Generated Successfully")
                .build();
    }

    private InvoiceResponseDTO convertToResponse(Invoice invoice) {

        List<InvoiceItemResponseDTO> itemResponseList = new ArrayList<>();

        for (InvoiceItem item : invoice.getItems()) {

            List<InvoiceItemSpecificationResponseDTO> specificationList =
                    new ArrayList<>();

            for (InvoiceItemSpecification specification : item.getSpecifications()) {

                specificationList.add(
                        InvoiceItemSpecificationResponseDTO.builder()
                                .specificationName(specification.getSpecificationName())
                                .specificationValue(specification.getSpecificationValue())
                                .build()
                );
            }

            InvoiceItemResponseDTO itemResponse =
                    InvoiceItemResponseDTO.builder()
                            .invoiceItemId(item.getInvoiceItemId())
                            .productName(item.getProductName())
                            .brand(item.getBrand())
                            .variant(item.getVariant())
                            .serialNumber(item.getSerialNumber())
                            .quantity(item.getQuantity())
                            .price(item.getPrice())
                            .total(item.getTotal())
                            .specifications(specificationList)
                            .build();

            itemResponseList.add(itemResponse);
        }

        return InvoiceResponseDTO.builder()
                .invoiceNumber(invoice.getInvoiceNumber())
                .customerName(invoice.getCustomer().getCustomerName())
                .mobileNumber(invoice.getCustomer().getMobileNumber())
                .address(invoice.getCustomer().getAddress())
                .purchaseDate(invoice.getPurchaseDate())
                .paymentMode(invoice.getPaymentMode().name())
                .subTotal(invoice.getSubTotal())
                .discount(invoice.getDiscount())
                .grandTotal(invoice.getGrandTotal())
                .remarks(invoice.getRemarks())
                .items(itemResponseList)
                .message("Invoice Found Successfully")
                .build();
    }

    @Override
    public List<InvoiceResponseDTO> getAllInvoices() {
        return invoiceRepo.findAll()
                .stream()
                .map(invoice -> InvoiceResponseDTO.builder()
                        .invoiceNumber(invoice.getInvoiceNumber())
                        .customerName(invoice.getCustomer().getCustomerName())
                        .grandTotal(invoice.getGrandTotal())
                        .message("Invoice Found")
                        .build())
                .toList();
    }

    @Override
    public InvoiceResponseDTO getInvoiceByNumber(String invoiceNumber) {

        Invoice invoice = invoiceRepo.findByInvoiceNumber(invoiceNumber)
                .orElseThrow(() ->
                        new RuntimeException("Invoice Not Found"));

        List<InvoiceItemResponseDTO> itemResponseList = new ArrayList<>();

        for (InvoiceItem item : invoice.getItems()) {

            System.out.println("Invoice Item ID: " + item.getInvoiceItemId());
            System.out.println("Specifications Count: " + item.getSpecifications().size());

            List<InvoiceItemSpecificationResponseDTO> specificationList =
                    new ArrayList<>();

            // Copy Invoice Item Specifications
            for (InvoiceItemSpecification specification : item.getSpecifications()) {

                InvoiceItemSpecificationResponseDTO specificationDTO =
                        InvoiceItemSpecificationResponseDTO.builder()
                                .specificationName(specification.getSpecificationName())
                                .specificationValue(specification.getSpecificationValue())
                                .build();

                specificationList.add(specificationDTO);
            }

            InvoiceItemResponseDTO itemDTO =
                    InvoiceItemResponseDTO.builder()
                            .invoiceItemId(item.getInvoiceItemId())
                            .productName(item.getProduct().getModelName())
                            .brand(item.getProduct().getBrand())
                            .variant(item.getProduct().getVariant())
                            .serialNumber(item.getInventry().getSerialNumber())
                            .quantity(item.getQuantity())
                            .price(item.getPrice())
                            .total(item.getTotal())
                            .specifications(specificationList)
                            .build();

            itemResponseList.add(itemDTO);
        }

        return InvoiceResponseDTO.builder()
                .invoiceNumber(invoice.getInvoiceNumber())
                .customerName(invoice.getCustomer().getCustomerName())
                .mobileNumber(invoice.getCustomer().getMobileNumber())
                .address(invoice.getCustomer().getAddress())
                .purchaseDate(invoice.getPurchaseDate())
                .paymentMode(String.valueOf(invoice.getPaymentMode()))
                .subTotal(invoice.getSubTotal())
                .discount(invoice.getDiscount())
                .grandTotal(invoice.getGrandTotal())
                .remarks(invoice.getRemarks())
                .items(itemResponseList)
                .message("Invoice Found Successfully")
                .build();
    }

    @Override
    public List<InvoiceResponseDTO> getInvoicesByMobileNumber(String mobileNumber) {

        List<Invoice> invoices = invoiceRepo.findByCustomerMobileNumber(mobileNumber);

        if (invoices.isEmpty()) {
            throw new RuntimeException("No invoices found for mobile number: " + mobileNumber);
        }

        List<InvoiceResponseDTO> responseList = new ArrayList<>();

        for (Invoice invoice : invoices) {
            responseList.add(convertToResponse(invoice));
        }

        return responseList;
    }

    @Override
    public List<InvoiceResponseDTO> searchInvoiceByDate(LocalDate purchaseDate) {

        List<Invoice> invoices = invoiceRepo.findByPurchaseDate(purchaseDate);

        if (invoices.isEmpty()) {
            throw new RuntimeException("No Invoice Found for " + purchaseDate);
        }

        return invoices.stream()
                .map(this::convertToResponse)
                .toList();
    }

    @Override
    public List<InvoiceResponseDTO> searchInvoiceBetweenDates(LocalDate startDate,
                                                              LocalDate endDate) {

        List<Invoice> invoices =
                invoiceRepo.findByPurchaseDateBetween(startDate, endDate);

        if (invoices.isEmpty()) {
            throw new RuntimeException(
                    "No invoices found between " + startDate + " and " + endDate);
        }

        return invoices.stream()
                .map(this::convertToResponse)
                .toList();
    }

    private String generateInvoiceNumber() {

        long count = invoiceRepo.count() + 1;

        return "INV"
                + java.time.Year.now().getValue()
                + String.format("%05d", count);
    }
}