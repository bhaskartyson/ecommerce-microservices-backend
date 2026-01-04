package com.ecommerce.paymentservice.service;

import java.util.Random;

import org.springframework.stereotype.Service;

@Service
public class PaymentProcessor {

	 private final Random random = new Random();

	 public boolean processPayment(Long orderId) {
		    return new Random().nextBoolean();
		}


	
}
