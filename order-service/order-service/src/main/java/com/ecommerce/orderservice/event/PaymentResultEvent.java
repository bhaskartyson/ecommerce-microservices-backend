package com.ecommerce.orderservice.event;

public class PaymentResultEvent {

	
	 private Long orderId;
	    private String paymentStatus; // SUCCESS / FAILED
	    private String reason;

	    public PaymentResultEvent() {
	    }

	    public Long getOrderId() {
	        return orderId;
	    }

	    public void setOrderId(Long orderId) {
	        this.orderId = orderId;
	    }

	    public String getPaymentStatus() {
	        return paymentStatus;
	    }

	    public void setPaymentStatus(String paymentStatus) {
	        this.paymentStatus = paymentStatus;
	    }

	    public String getReason() {
	        return reason;
	    }

	    public void setReason(String reason) {
	        this.reason = reason;
	    }
	
}
