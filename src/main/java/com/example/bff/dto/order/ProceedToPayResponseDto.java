package com.example.bff.dto.order;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProceedToPayResponseDto {

    private String orderId;
    private String flightId;
    private String scheduleId;
    private String passengerId;
    private Integer numberOfSeats;
    private String totalAmount;
    private String paymentMethod;
    private String seatType;
    private String flightName;
    private String sourceName;
    private String destinationName;
    private String departureDate;
    private String arrivalDate;
    private String departureTime;
    private String arrivalTime;
    private boolean success;
    private String message;
    private boolean seatLocked;
}
