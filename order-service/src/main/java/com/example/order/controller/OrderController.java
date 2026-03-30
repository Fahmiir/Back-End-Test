package com.example.order.controller;

import com.example.order.entity.OrderEntity;
import com.example.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class OrderController {

    private final OrderService service;

    @PostMapping("/orders")
    public OrderEntity create(@RequestParam String customerId,
                              @RequestParam double amount) {
        return service.create(customerId, amount);
    }

    @GetMapping("/orders/{id}")
    public OrderEntity get(@PathVariable String id) {
        return service.get(id);
    }

    @PostMapping("/internal/orders/payment-result")
    public void update(@RequestParam String orderId,
                       @RequestParam String status) {
        service.updateStatus(orderId, status);
    }
}


