package com.example.bff.dto.flight;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FlightDtoResponse {
    private String flightId;

    @NotBlank(message = "Flight Name cannot be blank")
    private String flightName;

    @NotBlank(message = "Source Name cannot be blank")
    private String sourceName;

    @NotBlank(message = "Destination Name cannot be blank")
    private String destinationName;

    @Min(value = 0, message = "Price must be non-negative")
    private double price;

    @NotBlank(message = "Seat Type cannot be blank")
    private String seatType;

    @NotBlank(message = "additional Info cannot be blank")
    private String additionalInfo;

    @NotEmpty(message = "At Least one Schedule is required")
    @Valid
    private List<ScheduleDtoForResponse> schedules;
}
