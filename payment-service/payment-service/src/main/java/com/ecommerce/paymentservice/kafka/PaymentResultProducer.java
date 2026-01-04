package com.ecommerce.paymentservice.kafka;

import com.ecommerce.paymentservice.event.PaymentResultEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class PaymentResultProducer {

	private static final String TOPIC = "payment-result";

    private final KafkaTemplate<String, PaymentResultEvent> kafkaTemplate;

    public PaymentResultProducer(KafkaTemplate<String, PaymentResultEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishPaymentResult(PaymentResultEvent event) {
        kafkaTemplate.send(TOPIC, event.getOrderId().toString(), event);
    }
	
}
