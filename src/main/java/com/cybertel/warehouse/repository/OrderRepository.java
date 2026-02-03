package com.cybertel.warehouse.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cybertel.warehouse.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
	// find orders by status
    List<Order> findByStatus(String status);
}