package com.example.Billing.Controller;

import com.example.Billing.Service.PdfService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/staff/pdf")
@RequiredArgsConstructor
public class PdfController {

    private final PdfService pdfService;

    @GetMapping("/invoice/{invoiceNumber}")
    public ResponseEntity<byte[]> downloadInvoice(
            @PathVariable String invoiceNumber) {

        byte[] pdf = pdfService.generateInvoicePdf(invoiceNumber);

        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(MediaType.APPLICATION_PDF);

        headers.setContentDisposition(
                ContentDisposition.builder("attachment")
                        .filename(invoiceNumber + ".pdf")
                        .build());

        return ResponseEntity.ok()
                .headers(headers)
                .body(pdf);
    }
}
