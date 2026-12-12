package com.example.Ecommerce.repository;

import com.example.Ecommerce.entity.Order;
import com.example.Ecommerce.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
