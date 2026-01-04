package com.ecommerce.orderservice.event;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.ecommerce.orderservice.config.KafkaTopics;

@Component
public class OrderEventPublisherImpl implements OrderEventPublisher {


    private final KafkaTemplate<String, OrderPlacedEvent> kafkaTemplate;

    public OrderEventPublisherImpl(KafkaTemplate<String, OrderPlacedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void publishOrderPlaced(OrderPlacedEvent event) {
        kafkaTemplate.send(KafkaTopics.ORDER_PLACED, event);
        System.out.println("OrderPlaced event sent to Kafka");
    }

}
