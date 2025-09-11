package com.example.bff.dto.flight;

import lombok.Data;

@Data
public class UpdatePaymentStatusRequestDto {
    private String orderId;
    private String paymentStatus; // SUCCESS, FAILURE
}
