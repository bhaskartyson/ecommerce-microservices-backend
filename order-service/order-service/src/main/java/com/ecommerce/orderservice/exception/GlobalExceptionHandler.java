package com.ecommerce.orderservice.exception;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(OrderValidationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleOrderValidation(OrderValidationException ex) {
        return Map.of("error", ex.getMessage());
    }
	
	@ExceptionHandler(feign.FeignException.NotFound.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleFeign404(feign.FeignException ex) {

        ex.printStackTrace();   // 👈 THIS LINE

        return Map.of("error", "Invalid user or product");
    }
	
}
