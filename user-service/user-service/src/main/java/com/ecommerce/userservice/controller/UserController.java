package com.ecommerce.userservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.userservice.dto.UserRequest;
import com.ecommerce.userservice.dto.UserResponse;
import com.ecommerce.userservice.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {
	
	@Autowired
	UserService userService;
	
	 
	 @PostMapping
	    @ResponseStatus(HttpStatus.CREATED)
	    public UserResponse createUser(@Valid @RequestBody UserRequest request) {
	        return userService.createUser(request);
	    }



	    @GetMapping("/{id}")
	    public UserResponse getUserById(@PathVariable Long id) {
	        return userService.getUserById(id);
	    }
	    
	    
	    
}
