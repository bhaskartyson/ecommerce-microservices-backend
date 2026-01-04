package com.ecommerce.userservice.security;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

	 private static final String SECRET = "mysecretkeymysecretkeymysecretkey";
	    private static final long EXPIRATION_TIME = 1000 * 60 * 60; // 1 hour

	    private Key getSigningKey() {
	        return Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
	    }

	    public String generateToken(String username) {

	        return Jwts.builder()
	                .setSubject(username)
	                .setIssuedAt(new Date())
	                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
	                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
	                .compact();
	    }
	
}
