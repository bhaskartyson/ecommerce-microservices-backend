package com.ecommerce.orderservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ecommerce.orderservice.dto.ProductResponse;

@FeignClient(name = "product-service")
public interface ProductClient {

	
	  @GetMapping("/products/{id}")
	 ProductResponse getProductById(@PathVariable("id") Long id);
	  
	  @PutMapping("/products/{id}/reduce-stock")
	    void reduceStock(@PathVariable("id") Long id,
	                     @RequestParam("quantity") Integer quantity);
	  
	  @PutMapping("/products/restore-stock/{productId}")
	  void restoreStock(
	          @PathVariable Long productId,
	          @RequestParam Integer quantity
	  );

}
