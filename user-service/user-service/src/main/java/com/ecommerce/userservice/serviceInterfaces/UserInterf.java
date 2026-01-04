package com.ecommerce.userservice.serviceInterfaces;

import com.ecommerce.userservice.dto.UserRequest;
import com.ecommerce.userservice.dto.UserResponse;

public interface UserInterf {
	
	UserResponse createUser(UserRequest request);

    UserResponse getUserById(Long userId);

}
