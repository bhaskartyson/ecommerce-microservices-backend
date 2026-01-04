package com.ecommerce.productservice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.productservice.client.UserClient;
import com.ecommerce.productservice.dto.ProductRequest;
import com.ecommerce.productservice.dto.ProductResponse;
import com.ecommerce.productservice.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;
    private final UserClient userClient;

    public ProductController(ProductService productService, UserClient userClient) {
        this.productService = productService;
        this.userClient = userClient;
    }

    @GetMapping("/user/{id}")
    public String getProductWithUser(@PathVariable String id) {
        System.out.println("call triggered ===> " + id);
        String userInfo = userClient.getUserById(id);
        return "Product info with -> " + userInfo;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse createProduct(@Valid @RequestBody ProductRequest request) {
        return productService.createProduct(request);
    }

    @GetMapping("/{id}")
    public ProductResponse getProductById(@PathVariable Long id) {
        System.out.println("productId ===> " + id);
        return productService.getProductById(id);
    }
    
    @PutMapping("/{id}/reduce-stock")
    public void reduceStock(@PathVariable Long id,
                             @RequestParam Integer quantity) {
        productService.reduceStock(id, quantity);
    }
    
	@PutMapping("/restore-stock/{productId}")
	public void restoreStock(@PathVariable Long productId, @RequestParam Integer quantity) {
		productService.restoreStock(productId, quantity);
	}

    
    

}