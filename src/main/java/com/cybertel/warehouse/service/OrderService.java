package com.cybertel.warehouse.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.cybertel.warehouse.model.InventoryItem;
import com.cybertel.warehouse.model.Order;
import com.cybertel.warehouse.repository.InventoryRepository;
import com.cybertel.warehouse.repository.OrderRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepo;
    private final InventoryRepository invRepo;
    
    public OrderService(OrderRepository orderRepo,
            InventoryRepository invRepo) {
    	this.orderRepo = orderRepo;
    	this.invRepo = invRepo;
    }

    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }

    public Order createOrder(String sku, Integer quantity, String customer, String status) {
    	 InventoryItem item = invRepo.findBySku(sku)
    		        .orElseThrow(() -> new ResponseStatusException(
    		            HttpStatus.BAD_REQUEST,
    		            "SKU not found"
    		        ));

		if (item.getQuantity() < quantity) {
		    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Insufficient inventory");
		}
    	
    	Order order = new Order();
        order.setSku(sku);
        order.setQuantity(quantity);
        order.setCustomer(customer);
        order.setStatus(status);
        return orderRepo.save(order);
    }

    // Update order status
    public Order updateStatus(Long orderId, String newStatus) {
        Order order = orderRepo.findById(orderId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Order not found"
                ));

        String oldStatus = order.getStatus();
        order.setStatus(newStatus);
        Order savedOrder = orderRepo.save(order);

        // Deduct inventory only when marking as SHIPPED
        if ("SHIPPED".equalsIgnoreCase(newStatus) && !"SHIPPED".equalsIgnoreCase(oldStatus)) {
            InventoryItem item = invRepo.findBySku(order.getSku())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.BAD_REQUEST,
                            "SKU not found in inventory"
                    ));

            if (item.getQuantity() < order.getQuantity()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Insufficient inventory to ship"
                );
            }

            item.setQuantity(item.getQuantity() - order.getQuantity());
            invRepo.save(item);
        }

        return savedOrder;
    }
    
    
    public List<Order> getOrdersByStatus(String status) {
        return orderRepo.findByStatus(status);
    }
}
