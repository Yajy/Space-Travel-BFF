package com.example.bff.dto.order;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class MakePaymentRequestDto {
    @NotBlank(message = "Flight ID is required")
    private String flightId;

    @NotBlank(message = "Order Id is required")
    private String orderId;

    @NotBlank(message = "Schedule Id is required")
    private String scheduleId;

    @NotBlank(message = "Passenger ID is required")
    private String passengerId;

    @NotBlank(message = "Payment method is required")
    private String paymentMethod;
}
