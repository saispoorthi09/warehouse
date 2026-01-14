package com.warehouse.smartwarehouse.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private double size;
    private String unit; 
    private int demand;  
    private LocalDate expiryDate;
    private int priority;

    public Product() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getSize() { return size; }
    public void setSize(double size) { this.size = size; }
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
    public int getDemand() { return demand; }
    public void setDemand(int demand) { this.demand = demand; }
    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }
    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }
}