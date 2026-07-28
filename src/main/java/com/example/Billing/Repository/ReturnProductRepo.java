package com.example.Billing.Repository;

import com.example.Billing.Model.Invoice;
import com.example.Billing.Model.ReturnProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ReturnProductRepo extends JpaRepository<ReturnProduct,Long> {

    List<ReturnProduct> findByInvoice(Invoice invoice);

    List<ReturnProduct> findByReturnDate(LocalDate returnDate);

    List<ReturnProduct> findByReturnDateBetween(LocalDate startDate,
                                                LocalDate endDate);

    boolean existsByInventory_InventoryId(Long inventoryId);

    Long countByReturnIdIsNotNull();

    Long countByReturnDate(LocalDate returnDate);

    @Query("""
SELECT COALESCE(SUM(r.refundAmount),0)
FROM ReturnProduct r
""")
    Long getTotalRefundAmount();

    @Query("""
SELECT COALESCE(SUM(r.refundAmount),0)
FROM ReturnProduct r
WHERE r.returnDate = :date
""")
    Long getTodayRefundAmount(@Param("date") LocalDate date);

    List<ReturnProduct> findByInvoice_Customer_CustomerId(Long customerId);

    // Returns by customer and date
    List<ReturnProduct> findByInvoice_Customer_CustomerIdAndReturnDate(
            Long customerId,
            LocalDate returnDate
    );

    // Returns by customer between dates
    List<ReturnProduct> findByInvoice_Customer_CustomerIdAndReturnDateBetween(
            Long customerId,
            LocalDate startDate,
            LocalDate endDate
    );
}
