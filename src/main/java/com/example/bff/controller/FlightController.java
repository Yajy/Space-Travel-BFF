package com.example.bff.controller;

import com.example.bff.dto.flight.*;
import com.example.bff.service.FlightService;
import com.example.bff.util.DateUtils;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/flights")
@CrossOrigin(origins = "http://localhost:5173")
public class FlightController {

    @Autowired
    private FlightService flightService;

    @Autowired
    private DateUtils dateUtils;

    // GET /api/flights/search?source={source}&destination={destination}&date={YYYY-MM-DD}
    @GetMapping("/search")
    public ResponseEntity<SearchFlightsResponseDto> searchFlights(
            @RequestParam String source,
            @RequestParam String destination,
            @RequestParam(required = false) String date,
            @RequestParam(name = "page", defaultValue = "0") Integer page,
            @RequestParam(name = "size", defaultValue = "10") Integer size
    ) {

        System.out.println("BFF received - source: " + source + ", destination: " + destination +
                ", date: " + date + ", page: " + page + ", size: " + size);

        SearchFlightsRequestDto request = new SearchFlightsRequestDto();
        request.setSourceName(source);
        request.setDestinationName(destination);
        request.setDepartureDate(date);
        request.setPageNumber(page);
        request.setPageSize(size);

        System.out.println("BFF sending to flight service - pageNumber: " + request.getPageNumber() +
                ", pageSize: " + request.getPageSize());

        SearchFlightsResponseDto response = flightService.searchFlights(request);
        return ResponseEntity.ok(response);
    }

    // GET /api/flights/{flightId}?date={YYYY-MM-DD}
    @GetMapping("/{scheduleId}")
    public ResponseEntity<FlightDtoResponse> getFlightDetails(
        @PathVariable String scheduleId
    ) {
        FlightDtoResponse flight = flightService.getFlightDetails(scheduleId);
        if(flight.getFlightId().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Flight not found for scheduleId: " + scheduleId);
        }
        return ResponseEntity.ok(flight);
    }

    // POST /api/flights
    @PostMapping
    public ResponseEntity<FlightDtoResponse> createFlight(@Valid @RequestBody FlightDto request) {
        FlightDtoResponse createdFlight = flightService.createFlight(request);
        return ResponseEntity.ok(createdFlight);
    }
}
