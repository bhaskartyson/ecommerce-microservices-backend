package com.ecommerce.productservice.dto;

import java.util.Objects;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProductRequest {

	  @NotBlank
	    private String name;

	    @NotNull
	    private Double price;

	    @NotNull
	    private Integer stock;

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public Double getPrice() {
			return price;
		}

		public void setPrice(Double price) {
			this.price = price;
		}

		public Integer getStock() {
			return stock;
		}

		public void setStock(Integer stock) {
			this.stock = stock;
		}

		@Override
		public int hashCode() {
			return Objects.hash(name, price, stock);
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			ProductRequest other = (ProductRequest) obj;
			return Objects.equals(name, other.name) && Objects.equals(price, other.price)
					&& Objects.equals(stock, other.stock);
		}
	
	    
}
