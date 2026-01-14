package com.warehouse.smartwarehouse.service;

import com.warehouse.smartwarehouse.model.*;
import com.warehouse.smartwarehouse.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Comparator;

@Service
public class WarehouseManager {

    @Autowired private SlotRepository slotRepository;
    @Autowired private ProductRepository productRepository;
    @Autowired private AllocationRepository allocationRepository;

    @Transactional
    public String addAndAllocateProduct(Product product) {
        product.setPriority(PriorityCalculator.calculate(product));
        Product savedProduct = productRepository.save(product);

        // Fetch and Sort slots by ID to ensure consistent indexing
        List<Slot> allSlots = slotRepository.findAll();
        allSlots.sort(Comparator.comparing(Slot::getId));

        Slot bestSlot = findOptimalSlot(allSlots, product.getPriority());

        if (bestSlot != null) {
            bestSlot.setCurrentProduct(savedProduct);
            slotRepository.save(bestSlot);
            allocationRepository.save(new Allocation(savedProduct, bestSlot));
            return "Allocated to " + bestSlot.getId();
        }
        return "Warehouse Full";
    }

    private Slot findOptimalSlot(List<Slot> slots, int priority) {
        int start = 5, end = 15;
        if (priority > 75) { start = 0; end = 5; }
        else if (priority < 25) { start = 15; end = 20; }

        // Search in the priority zone
        for (int i = start; i < Math.min(end, slots.size()); i++) {
            if (!slots.get(i).isOccupied()) return slots.get(i);
        }
        
        // Fallback: search everywhere if priority zone is full
        return slots.stream()
                    .filter(s -> !s.isOccupied())
                    .findFirst()
                    .orElse(null);
    }

    public List<Slot> rebuildAndGetSlots() {
        List<Slot> slots = slotRepository.findAll();
        // Sorting ensures Slot 116 doesn't "move" or disappear from the grid
        slots.sort(Comparator.comparing(Slot::getId));
        return slots;
    }

// 🔍 Search products by name
public List<Product> searchProducts(String name) {
    return productRepository.findByNameContainingIgnoreCase(name);
}
}
