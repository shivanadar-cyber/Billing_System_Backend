package com.example.Billing.Service;

import com.example.Billing.InventoryStatus;
import com.example.Billing.Model.Inventory;
import com.example.Billing.Model.Product;
import com.example.Billing.Repository.InventryRepo;
import com.example.Billing.Repository.ProductRepo;
import com.example.Billing.dto.StockResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventryServiceImpl implements InventryService{

    @Autowired
    InventryRepo repo;
    @Autowired
            ProductRepo pro;

     InventryServiceImpl(InventryRepo repo, ProductRepo pro) {
         this.repo = repo;
         this.pro=pro;
     }
    @Override
    public Inventory addinventry(Inventory inventory) {

        Product product = pro.findById(inventory.getProduct().getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        inventory.setProduct(product);

        if (inventory.getStatus() == null) {
            inventory.setStatus(InventoryStatus.AVAILABLE);
        }

        return repo.save(inventory);
    }

    @Override
    public List<Inventory> getAll() {
        return repo.findAll();
    }

    @Override
    public Inventory getById(Long id) {
        return repo.findById(id)
                .orElseThrow(()->new RuntimeException("Inventory Not Found"));
    }

    @Override
    public Inventory update(Long id, Inventory inventry) {
        Inventory existing=getById(id);

        existing.setSerialNumber(inventry.getSerialNumber());
        existing.setStatus(inventry.getStatus());

        return repo.save(existing);
    }

    @Override
    public void delete(Long id) {
         repo.delete(getById(id));
    }

    @Override
    public List<Inventory> getAvailableInventory() {
        return repo.findByStatus(InventoryStatus.AVAILABLE);
    }

    @Override
    public List<Inventory> getInventoryByProduct(Long productId) {
        return repo.findByProduct_ProductId(productId);
    }

    @Override
    public Inventory getBySerialNumber(String serialNumber) {

        return repo.findBySerialNumber(serialNumber)
                .orElseThrow(() ->
                        new RuntimeException("Serial Number Not Found"));

    }

    @Override
    public long getCurrentStock(Long productId) {

        return repo
                .countByProduct_ProductIdAndStatus(
                        productId,
                        InventoryStatus.AVAILABLE
                );
    }

    @Override
    public StockResponseDTO getStock(Long productId) {

        Product product = pro.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        long stock = repo.countByProduct_ProductIdAndStatus(
                productId,
                InventoryStatus.AVAILABLE
        );

        return new StockResponseDTO(
                product.getProductId(),
                product.getBrand(),
                product.getModelName(),
                product.getVariant(),
                (int) stock
        );
    }

    @Override
    public List<Inventory> getAvailableInventoryByProduct(Long productId) {

        return repo.findByProduct_ProductIdAndStatus(
                productId,
                InventoryStatus.AVAILABLE
        );

    }
}
