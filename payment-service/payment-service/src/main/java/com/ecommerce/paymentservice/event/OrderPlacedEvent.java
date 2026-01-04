package com.ecommerce.paymentservice.event;

import java.util.Objects;

public class OrderPlacedEvent {

	private Long orderId;
    private Long userId;
    private Long productId;
    private Integer quantity;
    private Double totalAmount;
    private String status;
	public Long getOrderId() {
		return orderId;
	}
	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public Long getProductId() {
		return productId;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public Double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	@Override
	public int hashCode() {
		return Objects.hash(orderId, productId, quantity, status, totalAmount, userId);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		OrderPlacedEvent other = (OrderPlacedEvent) obj;
		return Objects.equals(orderId, other.orderId) && Objects.equals(productId, other.productId)
				&& Objects.equals(quantity, other.quantity) && Objects.equals(status, other.status)
				&& Objects.equals(totalAmount, other.totalAmount) && Objects.equals(userId, other.userId);
	}
    
    
	
}
