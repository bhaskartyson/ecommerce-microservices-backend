package com.ecommerce.apigateway.security;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class JwtAuthFilter  implements GlobalFilter{

	 private final JwtUtil jwtUtil;

	    public JwtAuthFilter(JwtUtil jwtUtil) {
	        this.jwtUtil = jwtUtil;
	    }
	    
	    @Override
	    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

	        String path = exchange.getRequest().getURI().getPath();
	        System.out.println("Gateway intercepted path = " + path);

	        // ✅ Allow auth endpoints (CORRECT)
	        if (path.equals("/auth/login") || path.equals("/auth/register")) {
	            return chain.filter(exchange);
	        }

	        String authHeader = exchange.getRequest()
	                .getHeaders()
	                .getFirst(HttpHeaders.AUTHORIZATION);

	        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
	            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
	            return exchange.getResponse().setComplete();
	        }

	        String token = authHeader.substring(7);

	        try {
	            jwtUtil.validateToken(token);
	        } catch (Exception e) {
	            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
	            return exchange.getResponse().setComplete();
	        }

	        return chain.filter(exchange);
	    }



	   
	
}
