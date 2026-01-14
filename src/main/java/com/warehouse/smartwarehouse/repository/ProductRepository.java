package com.warehouse.smartwarehouse.repository;

import com.warehouse.smartwarehouse.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // 🔍 Search product by name (case-insensitive)
    List<Product> findByNameContainingIgnoreCase(String name);

}
