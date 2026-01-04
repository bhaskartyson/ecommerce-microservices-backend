package com.ecommerce.userservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.userservice.dto.UserRequest;
import com.ecommerce.userservice.dto.UserResponse;
import com.ecommerce.userservice.exception.UserNotFoundException;
import com.ecommerce.userservice.model.User;
import com.ecommerce.userservice.repository.UserRepository;
import com.ecommerce.userservice.serviceInterfaces.UserInterf;

@Service
public class UserService implements UserInterf{

	@Autowired
	 private  UserRepository userRepository;
	 

	 @Override
	 public UserResponse createUser(UserRequest request) {

		 User user = new User();
		 user.setEmail(request.getEmail());
		 user.setName(request.getName());
		 user.setStatus("Active");
	 
	     // Save to DB
	     User savedUser = userRepository.save(user);

	     // Map to response DTO
	     return mapToResponse(savedUser);
	 }


	    @Override
	    public UserResponse getUserById(Long userId) {

	        User user = userRepository.findById(userId)
	                .orElseThrow(() -> new UserNotFoundException("User not found with id " + userId));

	        return mapToResponse(user);
	    }

	    private UserResponse mapToResponse(User user) {
	    	
	    	UserResponse response = new UserResponse();
	    	response.setEmail(user.getEmail());
	    	response.setId(user.getId());
	    	response.setName(user.getName());
	    	response.setStatus(user.getStatus());
	    	
	        return response;
	    }
	
}
