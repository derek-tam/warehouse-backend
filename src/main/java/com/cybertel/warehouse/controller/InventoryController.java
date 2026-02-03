package com.cybertel.warehouse.controller;

import com.cybertel.warehouse.model.InventoryItem;
import com.cybertel.warehouse.service.InventoryService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@CrossOrigin(origins = "http://localhost:5173")

public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) {
        this.service = service;
    }

    @GetMapping
    public List<InventoryItem> getInventory() {
        return service.getAllItems();
    }

    @PostMapping("/receive")
    public InventoryItem receiveGoods(@RequestBody InventoryItem request) {
        return service.receiveGoods(request.getSku(), request.getName(), request.getQuantity());
    }

    @PostMapping("/ship")
    public InventoryItem shipGoods(@RequestBody InventoryItem request) throws Exception {
        return service.shipGoods(request.getSku(), request.getQuantity());
    }
}
