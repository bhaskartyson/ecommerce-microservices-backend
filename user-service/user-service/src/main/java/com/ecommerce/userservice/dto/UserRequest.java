package com.ecommerce.userservice.dto;

import java.util.Objects;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;


public class UserRequest {
	

	 @NotBlank
	    private String name;

	    @Email
	    @NotBlank
	    private String email;

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		@Override
		public int hashCode() {
			return Objects.hash(email, name);
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			UserRequest other = (UserRequest) obj;
			return Objects.equals(email, other.email) && Objects.equals(name, other.name);
		}
	    
	    
	
}
