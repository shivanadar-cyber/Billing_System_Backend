package com.example.Billing.Service;

import com.example.Billing.Model.Invoice;
import com.example.Billing.Model.InvoiceItem;
import com.example.Billing.Model.InvoiceItemSpecification;
import com.example.Billing.Repository.InvoiceRepo;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayOutputStream;

@Service
@RequiredArgsConstructor
public class PdfServiceImpl implements PdfService {

    private final InvoiceRepo invoiceRepo;

    @Override
    @Transactional(readOnly = true)
    public byte[] generateInvoicePdf(String invoiceNumber) {

        Invoice invoice = invoiceRepo.findByInvoiceNumber(invoiceNumber)
                .orElseThrow(() -> new RuntimeException("Invoice Not Found"));

        // ==========================
        // DEBUG
        // ==========================
        System.out.println("Invoice Number : " + invoice.getInvoiceNumber());

        for (InvoiceItem item : invoice.getItems()) {

            System.out.println("--------------------------------");
            System.out.println("Product : " + item.getProductName());
            System.out.println("Specifications Count : " + item.getSpecifications().size());

            for (InvoiceItemSpecification specification : item.getSpecifications()) {

                System.out.println(
                        specification.getSpecificationName()
                                + " = "
                                + specification.getSpecificationValue());

            }
        }

        try {

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

            Document document = new Document(PageSize.A4);

            PdfWriter.getInstance(document, outputStream);

            document.open();

            // ==========================================
            // COMPANY HEADER
            // ==========================================

            Font titleFont = FontFactory.getFont(
                    FontFactory.HELVETICA_BOLD,
                    18);

            Paragraph title = new Paragraph(
                    "GOPAL MOBILE SALE & SERVICE",
                    titleFont);

            title.setAlignment(Element.ALIGN_CENTER);

            document.add(title);

            document.add(new Paragraph("Address : Mumbai"));
            document.add(new Paragraph("Phone : +91 9876543210"));

            document.add(new Paragraph("------------------------------------------------------------"));

            // ==========================================
            // INVOICE DETAILS
            // ==========================================

            document.add(new Paragraph("Invoice Number : " + invoice.getInvoiceNumber()));
            document.add(new Paragraph("Purchase Date : " + invoice.getPurchaseDate()));

            document.add(new Paragraph(""));

            // ==========================================
            // CUSTOMER DETAILS
            // ==========================================

            document.add(new Paragraph("Customer Name : "
                    + invoice.getCustomer().getCustomerName()));

            document.add(new Paragraph("Mobile Number : "
                    + invoice.getCustomer().getMobileNumber()));

            document.add(new Paragraph("Address : "
                    + invoice.getCustomer().getAddress()));

            document.add(new Paragraph(""));

            // ==========================================
            // PRODUCT TABLE
            // ==========================================

            PdfPTable productTable = new PdfPTable(6);

            productTable.setWidthPercentage(100);

            productTable.setWidths(new float[]{3f, 2f, 3f, 3f, 2f, 2f});

            productTable.addCell("Product");
            productTable.addCell("Brand");
            productTable.addCell("Variant");
            productTable.addCell("Serial No");
            productTable.addCell("Price");
            productTable.addCell("Total");

            for (InvoiceItem item : invoice.getItems()) {

                productTable.addCell(item.getProductName());
                productTable.addCell(item.getBrand());
                productTable.addCell(item.getVariant());
                productTable.addCell(item.getSerialNumber());
                productTable.addCell(String.valueOf(item.getPrice()));
                productTable.addCell(String.valueOf(item.getTotal()));

            }

            document.add(productTable);

            document.add(new Paragraph(""));

            // ==========================================
            // PRODUCT SPECIFICATIONS
            // ==========================================

            for (InvoiceItem item : invoice.getItems()) {

                Paragraph heading = new Paragraph(
                        "Specifications for : " + item.getProductName(),
                        FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13));

                heading.setSpacingBefore(10);

                document.add(heading);

                PdfPTable specificationTable = new PdfPTable(2);

                specificationTable.setWidthPercentage(70);

                specificationTable.setWidths(new float[]{3f, 5f});

                specificationTable.addCell("Specification");
                specificationTable.addCell("Value");

                if (item.getSpecifications() == null || item.getSpecifications().isEmpty()) {

                    specificationTable.addCell("No Specifications Found");
                    specificationTable.addCell("-");

                } else {

                    for (InvoiceItemSpecification specification : item.getSpecifications()) {

                        specificationTable.addCell(specification.getSpecificationName());

                        specificationTable.addCell(specification.getSpecificationValue());

                    }

                }

                specificationTable.setSpacingAfter(10);

                document.add(specificationTable);

            }

            // ==========================================
            // BILL SUMMARY
            // ==========================================

            document.add(new Paragraph(""));

            Paragraph summary = new Paragraph(
                    "Invoice Summary",
                    FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14));

            document.add(summary);

            document.add(new Paragraph(""));

            document.add(new Paragraph("Sub Total : ₹ " + invoice.getSubTotal()));
            document.add(new Paragraph("Discount : ₹ " + invoice.getDiscount()));
            document.add(new Paragraph("Grand Total : ₹ " + invoice.getGrandTotal()));
            document.add(new Paragraph("Payment Mode : " + invoice.getPaymentMode()));
            document.add(new Paragraph("Remarks : " + invoice.getRemarks()));

            document.add(new Paragraph(""));

            // ==========================================
            // FOOTER
            // ==========================================

            Paragraph footer = new Paragraph(
                    "Thank You For Shopping!\nVisit Again",
                    FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14));

            footer.setAlignment(Element.ALIGN_CENTER);

            document.add(footer);

            document.close();

            return outputStream.toByteArray();

        } catch (Exception e) {

            throw new RuntimeException("Error while generating PDF", e);

        }
    }
}