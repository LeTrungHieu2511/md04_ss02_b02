package com.example.md03.service;

import com.example.md03.repository.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public String healthCheck() {
        return "Order Service is Up";
    }
}