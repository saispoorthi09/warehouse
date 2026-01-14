package com.warehouse.smartwarehouse.model;

import jakarta.persistence.*;

@Entity
@Table(name = "slots")
public class Slot {
    @Id
    private String id; 
    private String zone;
    
    // We keep the field for DB storage, but we will make the getter smarter
    private boolean isOccupied;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "product_id")
    private Product currentProduct;

    public Slot() {}

    public Slot(String id, String zone) {
        this.id = id;
        this.zone = zone;
        this.isOccupied = false;
    }

    // --- IMPROVED LOGIC ---

    public boolean isOccupied() { 
        // Logic: If there is a product, it MUST be occupied. 
        // This fixes the "first item" bug if the boolean was saved incorrectly.
        return currentProduct != null || isOccupied; 
    }

    public void setCurrentProduct(Product currentProduct) { 
        this.currentProduct = currentProduct; 
        this.isOccupied = (currentProduct != null);
    }

    // Standard Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getZone() { return zone; }
    public void setZone(String zone) { this.zone = zone; }
    public void setOccupied(boolean occupied) { isOccupied = occupied; }
    public Product getCurrentProduct() { return currentProduct; }
}