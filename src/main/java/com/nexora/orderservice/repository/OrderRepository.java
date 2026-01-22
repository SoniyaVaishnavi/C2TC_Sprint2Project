package com.nexora.orderservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nexora.orderservice.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
