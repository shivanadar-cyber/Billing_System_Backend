package com.example.Billing.Repository;

import com.example.Billing.Model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CustomerRepo extends JpaRepository<Customer,Long> {

    Optional<Customer> findByMobileNumber(String mobileNumber);

    List<Customer> findByCustomerNameContainingIgnoreCase(String customerName);

    boolean existsByMobileNumber(String mobileNumber);


}
