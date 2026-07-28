package com.example.Billing.Service;

import com.example.Billing.Model.Product;
import com.example.Billing.Model.ProductSpecification;
import com.example.Billing.Repository.InventryRepo;
import com.example.Billing.Repository.ProductRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService{

    ProductRepo repo;
    InventryRepo inventryRepo;

    public ProductServiceImpl(ProductRepo repo) {
        this.repo = repo;
    }

    @Override
    public Product save(Product product) {

        if (product.getActive() == null) {
            product.setActive(true);
        }

        if (product.getSpecifications() != null) {
            for (ProductSpecification spec : product.getSpecifications()) {
                spec.setProduct(product);
            }
        }

        return repo.save(product);
    }

    @Override
    public List<Product> getAll() {
        return repo.findAll();
    }

    @Override
    public Product getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @Override
    public Product update(Long id, Product product) {

        Product existingProduct = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product Not Found"));

        existingProduct.setBrand(product.getBrand());
        existingProduct.setModelName(product.getModelName());
        existingProduct.setVariant(product.getVariant());
        existingProduct.setSellingPrice(product.getSellingPrice());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setActive(product.getActive());
        existingProduct.setCategory(product.getCategory());

        // Update Specifications
        existingProduct.getSpecifications().clear();

        if (product.getSpecifications() != null) {

            for (ProductSpecification specification : product.getSpecifications()) {

                specification.setProduct(existingProduct);

                existingProduct.getSpecifications().add(specification);
            }
        }

        return repo.save(existingProduct);

    }

    @Override
    public void delete(Long id) {

        Product product = getById(id);

        product.setActive(false);

        repo.save(product);
    }
}
