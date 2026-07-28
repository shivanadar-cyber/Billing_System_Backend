package com.example.Billing.Controller;

import com.example.Billing.Model.Inventory;
import com.example.Billing.Service.InventryService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin/inventory")
public class InventryController {

    InventryService service;

    public InventryController(InventryService service){
        this.service=service;
    }

    @PostMapping
    public Inventory save(@RequestBody Inventory inventory){
        return service.addinventry(inventory);
    }

    @GetMapping
    public List<Inventory> getAll(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Inventory getById(@PathVariable Long id){
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Inventory update(@PathVariable Long id,
                            @RequestBody Inventory inventory){

        return service.update(id,inventory);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){

        service.delete(id);

        return "Deleted Successfully";

    }

    @GetMapping("/available")
    public List<Inventory> getAvailableInventory() {
        return service.getAvailableInventory();
    }

    @GetMapping("/product/{productId}")
    public List<Inventory> getInventoryByProduct(@PathVariable Long productId) {

        return service.getInventoryByProduct(productId);

    }

    @GetMapping("/serial/{serialNumber}")
    public Inventory getBySerialNumber(@PathVariable String serialNumber) {

        return service.getBySerialNumber(serialNumber);

    }

    @GetMapping("/product/{productId}/stock")
    public Long getCurrentStock(@PathVariable Long productId) {

        return service.getCurrentStock(productId);

    }

    @GetMapping("/product/{productId}/available")
    public List<Inventory> getAvailableInventoryByProduct(
            @PathVariable Long productId) {

        return service.getAvailableInventoryByProduct(productId);

    }

}
