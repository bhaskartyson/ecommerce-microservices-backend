package com.ecommerce.orderservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.orderservice.client.ProductClient;
import com.ecommerce.orderservice.client.UserClient;
import com.ecommerce.orderservice.event.OrderEventPublisher;
import com.ecommerce.orderservice.event.OrderPlacedEvent;
import com.ecommerce.orderservice.model.Order;
import com.ecommerce.orderservice.repository.OrderRepository;
import com.ecommerce.orderservice.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

	private final UserClient userClient;
	private final ProductClient productClient;

	@Autowired
	OrderRepository orderRepository;

	@Autowired
	OrderService orderService;

	private final OrderEventPublisher orderEventPublisher;

	public OrderController(OrderRepository orderRepository, UserClient userClient, ProductClient productClient,
			OrderEventPublisher orderEventPublisher) {
		this.orderRepository = orderRepository;
		this.userClient = userClient;
		this.productClient = productClient;
		this.orderEventPublisher = orderEventPublisher;
	}

//	@GetMapping("/test/{userId}/{productId}")
//	public String testOrder(@PathVariable Long userId, @PathVariable Long productId) {
//
//		String user = userClient.getUserById(userId);
//		String product = productClient.getProductById(productId);
//
//		return "Order test -> " + user + " | " + product;
//	}

	@GetMapping("/ping")
	public String ping() {
		return "order service up";
	}

//	@PostMapping
//	public Order createOrder(@RequestBody Order order) {
//		order.setStatus("CREATED");
//		return orderRepository.save(order);
//	}

	@PostMapping
	public Order createOrder(@RequestBody Order order) {

		// validate user
		userClient.getUserById(1L);

		// validate product
		productClient.getProductById(order.getProductId());

		// save CREATED
		order.setStatus("CREATED");
		Order savedOrder = orderRepository.save(order);

		try {
			// reduce stock
			productClient.reduceStock(savedOrder.getProductId(), savedOrder.getQuantity());

			// mark CONFIRMED
			savedOrder.setStatus("CONFIRMED");
			Order confirmedOrder = orderRepository.save(savedOrder);

			OrderPlacedEvent event = new OrderPlacedEvent();
			event.setOrderId(confirmedOrder.getId());
			event.setUserId(confirmedOrder.getUserId());
			event.setProductId(confirmedOrder.getProductId());
			event.setQuantity(confirmedOrder.getQuantity());
			event.setTotalAmount(confirmedOrder.getTotalAmount());
			event.setStatus(confirmedOrder.getStatus());

			orderEventPublisher.publishOrderPlaced(event);

			return confirmedOrder;

		} catch (Exception e) {
			savedOrder.setStatus("FAILED");
			orderRepository.save(savedOrder);
			throw e;
		}
	}
	
	
//	@PostMapping
//	public Order createOrder(@RequestBody Order order) {
//
//	    // TEMP: no feign, no validation
//	    order.setStatus("CREATED");
//
//	    return orderRepository.save(order);
//	}


}
