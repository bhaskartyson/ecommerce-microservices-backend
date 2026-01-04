package com.ecommerce.notificationservice.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.ecommerce.notificationservice.event.PaymentResultEvent;

@Service
public class NotificationConsumer {
	
	 @KafkaListener(topics = "payment-result", groupId = "notification-group")
	    public void consume(PaymentResultEvent event) {

	        if ("SUCCESS".equals(event.getPaymentStatus())) {
	            System.out.println(
	                    "Notification: Payment SUCCESS for order "
	                            + event.getOrderId()
	                            + " → Email sent"
	            );
	        } else {
	            System.out.println(
	                    "Notification: Payment FAILED for order "
	                            + event.getOrderId()
	                            + " → Email sent | Reason: "
	                            + event.getReason()
	            );
	        }
	    }

}
