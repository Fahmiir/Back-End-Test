package com.example.order.service;

import com.example.order.entity.*;
import com.example.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.order.enums.OrderStatus;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository repo;

    public OrderEntity create(String customerId, double amount) {
        OrderEntity o = OrderEntity.builder()
                .id(UUID.randomUUID().toString())
                .orderNo("ORD-" + System.currentTimeMillis())
                .customerId(customerId)
                .amount(java.math.BigDecimal.valueOf(amount))
                .currency("IDR")
                .status(OrderStatus.PENDING_PAYMENT)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        return repo.save(o);
    }

    public OrderEntity get(String id) {
        return repo.findById(id).orElseThrow();
    }

    public void updateStatus(String orderId, String status) {
        OrderEntity o = get(orderId);

        if (o.getStatus() == OrderStatus.PAID) return;

        if ("SUCCESS".equals(status)) o.setStatus(OrderStatus.PAID);
        else o.setStatus(OrderStatus.PAYMENT_FAILED);

        repo.save(o);

    }
}
