package com.example.bff.dto.order;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MakePaymentResponseDto {
    private String orderId;
    private String flightName;
    private String sourceName;
    private String destinationName;
    private Double price;
    private String departureDate;
    private String arrivalDate;
    private String departureTime;
    private String arrivalTime;
    private String seatType;
    private String additionalInfo;
    private String paymentStatus;
}
