package com.ecommerce.productservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.productservice.dto.ProductRequest;
import com.ecommerce.productservice.dto.ProductResponse;
import com.ecommerce.productservice.exception.ProductNotFoundException;
import com.ecommerce.productservice.model.Product;
import com.ecommerce.productservice.repository.ProductRepository;
import com.ecommerce.productservice.serviceintf.ProductServiceInterf;

import jakarta.transaction.Transactional;


@Service
public class ProductService implements ProductServiceInterf{

	@Autowired
	 private  ProductRepository productRepository;

	  

	    @Override
	    public ProductResponse createProduct(ProductRequest request) {

	        Product product = new Product();
	        product.setName(request.getName());
	        product.setPrice(request.getPrice());
	        product.setStock(request.getStock());

	        Product savedProduct = productRepository.save(product);

	        return mapToResponse(savedProduct);
	    }
	    
	    @Override
	    public ProductResponse getProductById(Long productId) {
	    	System.out.println("productId===>"+productId);
	        Product product = productRepository.findById(productId)
	                .orElseThrow(() -> new ProductNotFoundException(
	                        "Product not found with id " + productId));

	        return mapToResponse(product);
	    }

	    private ProductResponse mapToResponse(Product product) {
	        ProductResponse response = new ProductResponse();
	        response.setId(product.getId());
	        response.setName(product.getName());
	        response.setPrice(product.getPrice());
	        response.setStock(product.getStock());
	        return response;
	    }
	    
	    
	    @Override
	    public void reduceStock(Long productId, Integer quantity) {

	        Product product = productRepository.findById(productId)
	                .orElseThrow(() ->
	                        new ProductNotFoundException("Product not found with id " + productId));

	        if (product.getStock() < quantity) {
	            throw new RuntimeException("Insufficient stock");
	        }

	        product.setStock(product.getStock() - quantity);
	        productRepository.save(product);
	    }
	    
	    @Transactional
	    public void restoreStock(Long productId, Integer quantity) {

	        Product product = productRepository.findById(productId)
	                .orElseThrow(() -> new RuntimeException("Product not found"));

	        product.setStock(product.getStock() + quantity);
	    }


	
}
