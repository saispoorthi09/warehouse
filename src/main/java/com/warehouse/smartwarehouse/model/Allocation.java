package com.warehouse.smartwarehouse.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Allocation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Product product;

    @ManyToOne
    private Slot slot;

    private LocalDateTime allocatedAt;

    public Allocation() {}

    public Allocation(Product product, Slot slot) {
        this.product = product;
        this.slot = slot;
        this.allocatedAt = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public Product getProduct() { return product; }
    public Slot getSlot() { return slot; }
    public LocalDateTime getAllocatedAt() { return allocatedAt; }
}