package com.example.Billing.Repository;

import com.example.Billing.InventoryStatus;
import com.example.Billing.Model.Inventory;
import com.example.Billing.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface InventryRepo extends JpaRepository<Inventory,Long> {

    List<Inventory> findByStatus(InventoryStatus status);
    List<Inventory> findByProduct_ProductId(Long productId);
    Optional<Inventory> findBySerialNumber(String serialNumber);
    long countByProduct_ProductIdAndStatus(Long productId,
                                           InventoryStatus status);

    List<Inventory> findByProduct_ProductIdAndStatus(Long productId,
                                                     InventoryStatus status);

    long countByStatus(InventoryStatus status);

    void deleteByProduct(Product product);
}
