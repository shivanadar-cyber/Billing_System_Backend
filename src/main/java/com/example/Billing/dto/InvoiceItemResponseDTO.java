package com.example.Billing.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InvoiceItemResponseDTO {

    private Long invoiceItemId;

    private String productName;

    private String brand;

    private String variant;

    private String serialNumber;

    private Integer quantity;

    private Long price;

    private Long total;

    private List<InvoiceItemSpecificationResponseDTO> specifications;
}
