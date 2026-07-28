package com.example.Billing.Controller;

import com.example.Billing.Service.ExchangeService;
import com.example.Billing.dto.ExchangeRequestDTO;
import com.example.Billing.dto.ExchangeResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/staff/exchanges")
@RequiredArgsConstructor
public class ExchangeController {

    private final ExchangeService exchangeService;

    @PostMapping
    public ExchangeResponseDTO exchangeProduct(
            @RequestBody ExchangeRequestDTO request) {

        return exchangeService.exchangeProduct(request);
    }

    @GetMapping
    public List<ExchangeResponseDTO> getAllExchanges() {

        return exchangeService.getAllExchanges();
    }

    @GetMapping("/{id}")
    public ExchangeResponseDTO getExchangeById(
            @PathVariable Long id) {

        return exchangeService.getExchangeById(id);
    }

    @GetMapping("/date/{date}")
    public List<ExchangeResponseDTO> getExchangeByDate(
            @PathVariable
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date) {

        return exchangeService.getExchangeByDate(date);
    }

    @GetMapping("/date-range")
    public List<ExchangeResponseDTO> getExchangeBetweenDates(

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate startDate,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate endDate) {

        return exchangeService.getExchangeBetweenDates(startDate, endDate);
    }

}
