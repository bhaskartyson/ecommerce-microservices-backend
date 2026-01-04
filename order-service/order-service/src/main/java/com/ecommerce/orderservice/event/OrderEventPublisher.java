package com.ecommerce.orderservice.event;

public interface OrderEventPublisher {

	void publishOrderPlaced(OrderPlacedEvent event);
	
}
