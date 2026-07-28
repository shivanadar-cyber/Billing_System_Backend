package com.example.Billing.Repository;

import com.example.Billing.Model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface InvoiceRepo extends JpaRepository<Invoice,Long> {
    Optional<Invoice> findByInvoiceNumber(String invoiceNumber);
    Optional<Invoice> findTopByOrderByInvoiceIdDesc();
    List<Invoice> findByCustomer_CustomerId(Long customerId);
    List<Invoice> findByCustomerMobileNumber(String mobileNumber);

    List<Invoice> findByPurchaseDate(LocalDate purchaseDate);

    List<Invoice> findByPurchaseDateBetween(LocalDate startDate,
                                            LocalDate endDate);
    @Query("SELECT SUM(i.grandTotal) FROM Invoice i")
    Long sumGrandTotalBy();

    @Query("SELECT SUM(i.grandTotal) FROM Invoice i WHERE i.purchaseDate = :purchaseDate")
    Long sumGrandTotalByPurchaseDate(@Param("purchaseDate") LocalDate purchaseDate);

    @Query("""
        SELECT DISTINCT i
        FROM Invoice i
        LEFT JOIN FETCH i.items item
        LEFT JOIN FETCH item.specifications
        LEFT JOIN FETCH i.customer
        WHERE i.invoiceNumber = :invoiceNumber
        """)
    Optional<Invoice> findInvoiceWithDetails(@Param("invoiceNumber") String invoiceNumber);

    // First purchase
    Invoice findFirstByCustomer_CustomerIdOrderByPurchaseDateAsc(Long customerId);

    // Last purchase
    Invoice findFirstByCustomer_CustomerIdOrderByPurchaseDateDesc(Long customerId);

    // Total invoices
    long countByCustomer_CustomerId(Long customerId);

    // Purchase history (sorted by latest)
    List<Invoice> findByCustomer_CustomerIdOrderByPurchaseDateDesc(Long customerId);

    // Purchase history between dates (optional)
    List<Invoice> findByCustomer_CustomerIdAndPurchaseDateBetween(
            Long customerId,
            LocalDate startDate,
            LocalDate endDate
    );

}

