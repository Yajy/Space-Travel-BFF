package com.example.bff.dto.order;

public class UpdateOrderResponseDto {
    private String orderId;
    private boolean success;
    private String message;
    private String orderStatus;
    private String paymentStatus;

    // Constructors
    public UpdateOrderResponseDto() {}

    public UpdateOrderResponseDto(String orderId, boolean success, String message, String orderStatus, String paymentStatus) {
        this.orderId = orderId;
        this.success = success;
        this.message = message;
        this.orderStatus = orderStatus;
        this.paymentStatus = paymentStatus;
    }

    // Getters and Setters
    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
}
