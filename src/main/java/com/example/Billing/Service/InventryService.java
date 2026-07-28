package com.example.Billing.Service;

import com.example.Billing.Model.Inventory;
import com.example.Billing.dto.StockResponseDTO;

import java.util.List;

public interface InventryService {

    Inventory addinventry(Inventory inventry);

    List<Inventory> getAll();

    Inventory getById(Long id);

    Inventory update(Long id, Inventory inventry);

    void delete(Long id);

    List<Inventory> getAvailableInventory();

    List<Inventory> getInventoryByProduct(Long productId);

    Inventory getBySerialNumber(String serialNumber);

    long getCurrentStock(Long productId);

    StockResponseDTO getStock(Long productId);

    List<Inventory> getAvailableInventoryByProduct(Long productId);

}
