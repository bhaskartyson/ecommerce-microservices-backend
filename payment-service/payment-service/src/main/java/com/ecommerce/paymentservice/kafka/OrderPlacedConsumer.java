package com.ecommerce.paymentservice.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.ecommerce.paymentservice.event.OrderPlacedEvent;
import com.ecommerce.paymentservice.event.PaymentResultEvent;
import com.ecommerce.paymentservice.service.PaymentProcessor;

@Service
public class OrderPlacedConsumer {

	private final PaymentProcessor paymentProcessor;
	private final PaymentResultProducer paymentResultProducer;
	
	public OrderPlacedConsumer(PaymentProcessor paymentProcessor,PaymentResultProducer paymentResultProducer) {
		
		 this.paymentProcessor = paymentProcessor;
	        this.paymentResultProducer = paymentResultProducer;
		
	}
	
	 @KafkaListener(topics = "order-placed", groupId = "payment-group")
	 public void consume(OrderPlacedEvent event) {

	        System.out.println("Payment Service received order event: " + event.getOrderId());

	        boolean success = paymentProcessor.processPayment(event.getOrderId());

	        PaymentResultEvent resultEvent;

	        if (success) {
	            resultEvent = new PaymentResultEvent(
	                    event.getOrderId(),
	                    "SUCCESS",
	                    null
	            );
	        } else {
	            resultEvent = new PaymentResultEvent(
	                    event.getOrderId(),
	                    "FAILED",
	                    "Insufficient balance"
	            );
	        }

	        paymentResultProducer.publishPaymentResult(resultEvent);
	    }
	
	
}
