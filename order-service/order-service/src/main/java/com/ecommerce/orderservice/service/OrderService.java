package com.ecommerce.orderservice.service;

import org.springframework.stereotype.Service;

import com.ecommerce.orderservice.model.Order;
import com.ecommerce.orderservice.model.OrderStatus;
import com.ecommerce.orderservice.repository.OrderRepository;

import jakarta.transaction.Transactional;

@Service
public class OrderService {

	private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Transactional
    public Order saveCreatedOrder(Order order) {
        order.setStatus("CREATED");
        return orderRepository.save(order);
    }

    @Transactional
    public Order markConfirmed(Order order) {
        order.setStatus("CONFIRMED");
        return orderRepository.save(order);
    }

    @Transactional
    public Order markFailed(Order order) {
        order.setStatus("FAILED");
        return orderRepository.save(order);
    }
    
    @Transactional
    public void updateOrderStatus(Long orderId, String paymentStatus, String reason) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found: " + orderId));

        if ("SUCCESS".equals(paymentStatus)) {
            order.setStatus("Confirmed");
        } else {
            order.setStatus("Failed");
            order.setFailureReason(reason);
        }

        orderRepository.save(order);
    }

    
    public Order getOrderById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

	
}
