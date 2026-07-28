package com.example.Billing.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InvoiceItemSpecificationResponseDTO {

    private String specificationName;

    private String specificationValue;
}