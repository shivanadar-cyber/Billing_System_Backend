package com.example.Billing.Repository;

import com.example.Billing.Model.Exchange;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ExchangeRepo extends JpaRepository<Exchange,Long> {

    List<Exchange> findByExchangeDate(LocalDate exchangeDate);

    List<Exchange> findByExchangeDateBetween(
            LocalDate startDate,
            LocalDate endDate);

    List<Exchange> findByReturnProduct_Invoice_Customer_CustomerId(Long customerId);
}
