package com.example.bff.client;

import com.example.flight.v1.grpc.*;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Component;
import io.grpc.StatusRuntimeException;
import io.grpc.Status;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class FlightGrpcClient {

    @GrpcClient("flight")
    private FlightServiceGrpc.FlightServiceBlockingStub flightStub;

    public SearchFlightsResponse searchFlights(SearchFlightsRequest request) {
        try {
            log.debug("Searching flights with request: {}", request);
            return flightStub.searchFlights(request);
        } catch (StatusRuntimeException e) {
            log.error("Failed to search flights: {}", e.getMessage());
            handleGrpcError(e, "search flights");
            throw e;
        }
    }

    public GetFlightDetailsResponse getFlightDetails(GetFlightDetailsRequest request) {
        try {
            log.debug("Getting flight details for schedule ID: {}", request.getScheduleId());
            return flightStub.getFlightDetails(request);
        } catch (StatusRuntimeException e) {
            log.error("Failed to get flight details: {}", e.getMessage());
            handleGrpcError(e, "get flight details");
            throw e;
        }
    }

    public CreateFlightResponse createFlight(CreateFlightRequest request) {
        try {
            log.debug("Creating flight: {}", request.getFlight().getFlightName());
            return flightStub.createFlight(request);
        } catch (StatusRuntimeException e) {
            log.error("Failed to create flight: {}", e.getMessage());
            handleGrpcError(e, "create flight");
            throw e;
        }
    }

    public LockSeatsResponse lockSeats(LockSeatsRequest request) {
        try {
            log.debug("Locking seats for flight: {}", request.getFlightId());
            return flightStub.lockSeats(request);
        } catch (StatusRuntimeException e) {
            log.error("Failed to lock seats: {}", e.getMessage());
            handleGrpcError(e, "lock seats");
            throw e;
        }
    }

    public UpdatePaymentStatusResponse updatePaymentStatus(UpdatePaymentStatusRequest request) {
        try {
            log.debug("Updating payment status for order: {}", request.getOrderId());
            return flightStub.updatePaymentStatus(request);
        } catch (StatusRuntimeException e) {
            log.error("Failed to update payment status: {}", e.getMessage());
            handleGrpcError(e, "update payment status");
            throw e;
        }
    }

    private void handleGrpcError(StatusRuntimeException e, String operation) {
        if (e.getStatus().getCode() == Status.Code.UNAVAILABLE) {
            log.error("Flight service is unavailable for operation '{}'. Please ensure the flight service is running on localhost:11112", operation);
        } else if (e.getStatus().getCode() == Status.Code.DEADLINE_EXCEEDED) {
            log.error("Flight service timeout for operation '{}'", operation);
        } else {
            log.error("Flight service error for operation '{}': {}", operation, e.getStatus());
        }
    }
}
