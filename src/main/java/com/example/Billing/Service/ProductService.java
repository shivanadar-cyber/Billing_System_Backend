package com.example.Billing.Service;

import com.example.Billing.Model.Product;

import java.util.List;

public interface ProductService {

    Product save(Product product);

    List<Product> getAll();

    Product getById(Long id);

    Product update(Long id, Product product);

    void delete(Long id);
}
