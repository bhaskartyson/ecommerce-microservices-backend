package com.ecommerce.orderservice.dto;

import java.util.Objects;

public class UserResponse {

	 private Long id;
	    private String name;
	    private String email;
	    private String status;
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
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
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		@Override
		public int hashCode() {
			return Objects.hash(email, id, name, status);
		}
		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			UserResponse other = (UserResponse) obj;
			return Objects.equals(email, other.email) && Objects.equals(id, other.id)
					&& Objects.equals(name, other.name) && Objects.equals(status, other.status);
		}
	    
	    
	
}
