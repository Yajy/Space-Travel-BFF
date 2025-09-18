package com.example.bff.dto.flight;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ScheduleDtoForResponse {
    private String scheduleId;

    @NotBlank(message = "Departure time is required")
    @Pattern(
            regexp = "^(?:[01]\\d|2[0-3]):[0-5]\\d$",
            message = "Departure time must be in HH:mm format (e.g. 08:30)"
    )
    private String departureTime;

    @NotBlank(message = "Departure time is required")
    @Pattern(
            regexp = "^(?:[01]\\d|2[0-3]):[0-5]\\d$",
            message = "Departure time must be in HH:mm format (e.g. 08:30)"
    )
    private String arrivalTime;

    @Positive(message = "Available seats must be greater than 0")
    private int availableSeats;

    @NotBlank(message = "Availability status is required")
    @Pattern(
            regexp = "AVAILABLE|UNAVAILABLE|CANCELLED|FULL",
            message = "Availability status must be AVAILABLE, UNAVAILABLE, or CANCELLED"
    )
    private String availabilityStatus;
}
