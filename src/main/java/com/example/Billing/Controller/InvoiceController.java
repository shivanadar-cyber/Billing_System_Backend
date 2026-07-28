package com.example.Billing.Controller;

import com.example.Billing.Service.InvoiceService;
import com.example.Billing.dto.InvoiceRequestDTO;
import com.example.Billing.dto.InvoiceResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/staff/invoices")
@CrossOrigin("*")
public class InvoiceController {

    private final InvoiceService service;

    public InvoiceController(InvoiceService service) {
        this.service = service;
    }

    @PostMapping
    public InvoiceResponseDTO generateInvoice(
            @RequestBody InvoiceRequestDTO request) {

        return service.generateInvoice(request);

    }

    @GetMapping
    public List<InvoiceResponseDTO> getAllInvoices() {
        return service.getAllInvoices();
    }
    @GetMapping("/{invoiceNumber}")
    public ResponseEntity<InvoiceResponseDTO> getInvoiceByNumber(
            @PathVariable String invoiceNumber) {

        return ResponseEntity.ok(
                service.getInvoiceByNumber(invoiceNumber));
    }

    @GetMapping("/mobile/{mobileNumber}")
    public List<InvoiceResponseDTO> getInvoicesByMobileNumber(
            @PathVariable String mobileNumber) {

        return service.getInvoicesByMobileNumber(mobileNumber);
    }

    @GetMapping("/date/{purchaseDate}")
    public List<InvoiceResponseDTO> searchInvoiceByDate(
            @PathVariable LocalDate purchaseDate) {

        return service.searchInvoiceByDate(purchaseDate);
    }

    @GetMapping("/date-range")
    public List<InvoiceResponseDTO> searchInvoiceBetweenDates(

            @RequestParam LocalDate startDate,

            @RequestParam LocalDate endDate) {

        return service.searchInvoiceBetweenDates(startDate, endDate);
    }
}
