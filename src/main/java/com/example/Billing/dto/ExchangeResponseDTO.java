package com.example.Billing.dto;

import com.example.Billing.ExchangeStatus;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExchangeResponseDTO {

    private Long exchangeId;

    private String invoiceNumber;

    private String customerName;

    private String oldProductName;

    private String newProductName;

    private String oldSerialNumber;

    private String newSerialNumber;

    private LocalDate exchangeDate;

    private Long oldProductPrice;

    private Long newProductPrice;

    private Long priceDifference;

    private ExchangeStatus status;

    private String remarks;

    private String message;
}
