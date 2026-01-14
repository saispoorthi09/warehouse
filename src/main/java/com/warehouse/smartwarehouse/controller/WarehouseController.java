package com.warehouse.smartwarehouse.controller;

import com.warehouse.smartwarehouse.model.Product;
import com.warehouse.smartwarehouse.model.Slot; // Add this import
import com.warehouse.smartwarehouse.service.WarehouseManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/warehouse")
public class WarehouseController {

    @Autowired
    private WarehouseManager warehouseManager;

    @PostMapping("/add")
    public String addProduct(@RequestBody Product product) {
        // Validation to ensure product isn't empty
        if (product.getName() == null || product.getName().isEmpty()) {
            return "Error: Product name is required";
        }
        return warehouseManager.addAndAllocateProduct(product);
    }

    @GetMapping("/slots")
    public List<Slot> getSlots() {
        // Changed return type to List<Slot> for better JSON consistency
        return warehouseManager.rebuildAndGetSlots();
    }
    // 🔍 Search product API
@GetMapping("/products/search")
public List<Product> searchProducts(@RequestParam String name) {
    return warehouseManager.searchProducts(name);
}

}