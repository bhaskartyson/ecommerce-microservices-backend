package com.ecommerce.paymentservice.listener;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.ecommerce.paymentservice.event.OrderPlacedEvent;

@Component
public class OrderPlacedListener {
	
	
	 @KafkaListener(
		        topics = "order-placed",
		        groupId = "payment-group"
		    )
		    public void consume(OrderPlacedEvent event) {
		        System.out.println("Payment Service received order event: " + event.getOrderId());
		    }

}
