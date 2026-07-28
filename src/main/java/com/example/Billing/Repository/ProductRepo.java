package com.example.Billing.Repository;

import com.example.Billing.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepo extends JpaRepository<Product,Long> {
    List<Product> findByModelNameContainingIgnoreCase(String modelName);

    List<Product> findByBrandContainingIgnoreCase(String brand);

//    List<Product> findByCategory_CategoryNameContainingIgnoreCase(String name);
    List<Product> findByCategory_NameContainingIgnoreCase(String name);

}
