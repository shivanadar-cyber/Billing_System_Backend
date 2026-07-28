package com.example.Billing.Service;

import com.example.Billing.dto.ExchangeRequestDTO;
import com.example.Billing.dto.ExchangeResponseDTO;

import java.time.LocalDate;
import java.util.List;

public interface ExchangeService {

    ExchangeResponseDTO exchangeProduct(ExchangeRequestDTO request);

    List<ExchangeResponseDTO> getAllExchanges();

    ExchangeResponseDTO getExchangeById(Long exchangeId);

    List<ExchangeResponseDTO> getExchangeByDate(LocalDate exchangeDate);

    List<ExchangeResponseDTO> getExchangeBetweenDates(
            LocalDate startDate,
            LocalDate endDate);
}
