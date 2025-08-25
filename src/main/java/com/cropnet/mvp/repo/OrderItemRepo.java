package com.cropnet.mvp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cropnet.mvp.entity.OrderItem;

public interface OrderItemRepo extends JpaRepository<OrderItem, Long> {
    
}
