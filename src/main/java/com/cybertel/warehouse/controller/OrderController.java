package com.cybertel.warehouse.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cybertel.warehouse.model.Order;
import com.cybertel.warehouse.service.OrderService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:5173") // allow Vite frontend
@RequiredArgsConstructor
public class OrderController {
    private final OrderService service;
    
    public OrderController(OrderService service) {
        this.service = service;
    }

    @GetMapping("/all")
    public List<Order> getOrders() {
        return service.getAllOrders();
    }

    @PostMapping
    public Order createOrder(@RequestBody Order request) {
        Order saved = service.createOrder(request.getSku(), request.getQuantity(), request.getCustomer(), request.getStatus()); // service calls repo.save
        return saved;                         // returns JSON with id!
    }

    @PatchMapping("/{id}/status")
    public Order updateStatus(@PathVariable Long id, @RequestParam String status) {
        return service.updateStatus(id, status);
    }
    
    @GetMapping
    public List<Order> getOrdersForRole(@RequestParam(required = false) String role) {
        if ("WAREHOUSE_STAFF".equals(role)) {
            // staff sees only orders ready to ship
            return service.getOrdersByStatus("RECEIVED"); 
        } else {
            // manager sees all orders
            return service.getAllOrders();
        }
    }

}
