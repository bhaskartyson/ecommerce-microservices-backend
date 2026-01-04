package com.ecommerce.orderservice.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.ecommerce.orderservice.client.ProductClient;
import com.ecommerce.orderservice.event.PaymentResultEvent;
import com.ecommerce.orderservice.model.Order;
import com.ecommerce.orderservice.service.OrderService;

@Service
public class PaymentResultConsumer {


    private final OrderService orderService;
    private final ProductClient productClient;

    public PaymentResultConsumer(OrderService orderService,ProductClient productClient) {
        this.orderService = orderService;
        this.productClient=productClient;
    }

    @KafkaListener(topics = "payment-result", groupId = "order-service-group")
    public void consume(PaymentResultEvent event) {

        System.out.println(
                "Order Service received payment result for orderId="
                        + event.getOrderId()
                        + " status="
                        + event.getPaymentStatus()
        );

        orderService.updateOrderStatus(
                event.getOrderId(),
                event.getPaymentStatus(),
                event.getReason()
        );
        
        
     // 2️⃣ Compensation logic (ADD THIS HERE)
        if ("FAILED".equals(event.getPaymentStatus())) {

            Order order = orderService.getOrderById(event.getOrderId());

            productClient.restoreStock(
                    order.getProductId(),
                    order.getQuantity()
            );
    }
	
    
    }
    
}
