package com.example.bff.dto.order;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateOrderResponseDto {
    private String orderId;
    private String flightId;
    private String scheduleId;
    private String passengerId;
    private Integer numberOfSeats;
    private Double totalAmount;
    private String paymentMethod;
    private String orderStatus;
    private String paymentStatus;
    private String reservationId;
    private boolean success;
    private String message;
    private String createdAt;
}
