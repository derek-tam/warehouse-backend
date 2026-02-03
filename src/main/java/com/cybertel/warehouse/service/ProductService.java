package com.cybertel.warehouse.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cybertel.warehouse.model.InventoryItem;
import com.cybertel.warehouse.model.Product;
import com.cybertel.warehouse.repository.InventoryRepository;
import com.cybertel.warehouse.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepo;
    private final InventoryRepository inventoryRepo;
    
    public ProductService(ProductRepository productRepo,
            InventoryRepository inventoryRepo) {
    	this.productRepo = productRepo;
    	this.inventoryRepo = inventoryRepo;
    }

    public Product createProduct(Product product) {
        return productRepo.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    public Product updateProduct(Long id, Product updated) {
        Product p = productRepo.findById(id).orElseThrow();
        p.setProductName(updated.getProductName());
        p.setCategory(updated.getCategory());
        p.setProductCode(updated.getProductCode());
        return productRepo.save(p);
    }

    public void deleteProduct(Long id) {
        productRepo.deleteById(id);
    }

    // 🔥 STAFF ONLY
    public void receiveProduct(String sku, int quantity) {
        InventoryItem item = inventoryRepo.findBySku(sku)
            .orElse(new InventoryItem(null, sku, 0));

        item.setQuantity(item.getQuantity() + quantity);
        inventoryRepo.save(item);
    }
}
