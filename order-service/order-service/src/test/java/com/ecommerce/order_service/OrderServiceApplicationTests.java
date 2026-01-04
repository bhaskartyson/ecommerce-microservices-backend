package com.ecommerce.order_service;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import com.ecommerce.orderservice.OrderServiceApplication;

@Import(TestcontainersConfiguration.class)
@SpringBootTest(classes = OrderServiceApplication.class)
class OrderServiceApplicationTests {

	@Test
	void contextLoads() {
	}

}
