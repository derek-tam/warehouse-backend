package com.cybertel.warehouse.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cybertel.warehouse.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // 🔹 Find by SKU (used when receiving stock / preventing duplicates)
    Optional<Product> findBySku(String sku);

    // 🔹 Check SKU existence
    boolean existsBySku(String sku);

    // 🔹 Filter by category (optional, useful later)
    List<Product> findByCategory(String category);

    // 🔹 Search by product name (optional)
    List<Product> findByProductNameContainingIgnoreCase(String productName);
}
