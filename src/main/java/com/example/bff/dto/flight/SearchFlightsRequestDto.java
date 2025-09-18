package com.example.bff.dto.flight;

import lombok.Data;

@Data
public class SearchFlightsRequestDto {
    private String sourceName;
    private String destinationName;
    private String departureDate; // YYYY-MM-DD format - user-friendly input
    private Integer pageNumber;
    private Integer pageSize;
}
