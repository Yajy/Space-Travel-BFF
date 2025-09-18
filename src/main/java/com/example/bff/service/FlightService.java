package com.example.bff.service;

import com.example.bff.dto.flight.*;
import com.example.flight.v1.grpc.LockSeatsRequest;

public interface FlightService {
    SearchFlightsResponseDto searchFlights(SearchFlightsRequestDto request);
    FlightDtoResponse getFlightDetails(String scheduleId);
    FlightDtoResponse createFlight(FlightDto flight);
    LockSeatResponseDto lockSeats(LockSeatsRequest request);
    void updatePaymentStatus(UpdatePaymentStatusRequestDto request);
}
