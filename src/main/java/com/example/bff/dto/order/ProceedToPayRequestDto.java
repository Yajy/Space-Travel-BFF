package com.example.bff.dto.order;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProceedToPayRequestDto {

    @NotBlank(message = "Flight ID is required")
    private String flightId;

    @NotBlank(message = "Schedule ID is required")
    private String scheduleId;

    @NotBlank(message = "Passenger ID is required")
    private String passengerId;

    @NotNull(message = "Number of seats is required")
    @Positive(message = "Number of seats must be positive")
    private Integer numberOfSeats;

    private String departureDate;
}
