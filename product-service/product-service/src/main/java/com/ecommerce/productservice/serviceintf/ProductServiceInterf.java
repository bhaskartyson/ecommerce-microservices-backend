package com.ecommerce.productservice.serviceintf;

import com.ecommerce.productservice.dto.ProductRequest;
import com.ecommerce.productservice.dto.ProductResponse;

public interface ProductServiceInterf {
	
	ProductResponse createProduct(ProductRequest request);

    ProductResponse getProductById(Long productId);

    void reduceStock(Long productId, Integer quantity);

    
}
