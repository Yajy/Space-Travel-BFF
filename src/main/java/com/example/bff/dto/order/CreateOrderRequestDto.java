package com.example.bff.dto.order;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateOrderRequestDto {
    private String flightId;
    private String scheduleId;
    private String passengerId;
    private Integer numberOfSeats;
    private String departureDate;
}
