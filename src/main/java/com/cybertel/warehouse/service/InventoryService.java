package com.cybertel.warehouse.service;

import com.cybertel.warehouse.model.InventoryItem;
import com.cybertel.warehouse.repository.InventoryRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InventoryService {

    private final InventoryRepository repository;

    public InventoryService(InventoryRepository repository) {
        this.repository = repository;
    }

    public List<InventoryItem> getAllItems() {
        return repository.findAll();
    }

    public InventoryItem receiveGoods(String sku, String name, int qty) {
        InventoryItem item = repository.findBySku(sku)
                .orElse(new InventoryItem(sku, name, 0));
        item.setQuantity(item.getQuantity() + qty);
        return repository.save(item);
    }

    public InventoryItem shipGoods(String sku, int qty) throws Exception {
        InventoryItem item = repository.findBySku(sku)
                .orElseThrow(() -> new Exception("Item not found"));
        if(item.getQuantity() < qty) throw new Exception("Not enough stock");
        item.setQuantity(item.getQuantity() - qty);
        return repository.save(item);
    }
}
