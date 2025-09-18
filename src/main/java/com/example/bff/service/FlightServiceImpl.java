package com.example.bff.service;

import com.example.bff.client.FlightGrpcClient;
import com.example.bff.dto.flight.*;
import com.example.bff.mapper.FlightMapper;
import com.example.bff.util.DateUtils;
import com.example.flight.v1.grpc.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class FlightServiceImpl implements FlightService {

    private final FlightGrpcClient flightGrpcClient;
    private final FlightMapper flightMapper;
    private final DateUtils dateUtils;

    @Override
    public SearchFlightsResponseDto searchFlights(SearchFlightsRequestDto request) {
        if (request == null) {
            throw new IllegalArgumentException("Search request cannot be null");
        }

        SearchFlightsRequest grpcRequest = flightMapper.mapToSearchRequest(
            request.getSourceName(),
            request.getDestinationName(),
                request.getDepartureDate(),
                request.getPageNumber(),
                request.getPageSize()
        );

        SearchFlightsResponse grpcResponse = flightGrpcClient.searchFlights(grpcRequest);

        return flightMapper.mapSearchResponse(grpcResponse);
    }

    @Override
    public FlightDtoResponse getFlightDetails(String scheduleId) {
        if (scheduleId == null || scheduleId.trim().isEmpty()) {
            throw new IllegalArgumentException("Schedule ID cannot be null or empty");
        }

        GetFlightDetailsRequest grpcRequest = GetFlightDetailsRequest.newBuilder()
            .setScheduleId(scheduleId)
            .build();

        GetFlightDetailsResponse grpcResponse = flightGrpcClient.getFlightDetails(grpcRequest);

        return flightMapper.mapFlightDetails(grpcResponse.getFlight());
    }

    @Override
    public FlightDtoResponse createFlight(FlightDto flight) {
        if (flight == null) {
            throw new IllegalArgumentException("Flight data cannot be null");
        }

        Flight grpcFlight = buildGrpcFlight(flight);
        CreateFlightRequest grpcRequest = CreateFlightRequest.newBuilder()
            .setFlight(grpcFlight)
            .build();

        CreateFlightResponse grpcResponse = flightGrpcClient.createFlight(grpcRequest);
        return flightMapper.mapFlightDetails(grpcResponse.getFlight());
    }

    @Override
    public LockSeatResponseDto lockSeats(LockSeatsRequest grpcRequest) {
        if (grpcRequest == null) {
            throw new IllegalArgumentException("Lock seat request cannot be null");
        }

        LockSeatsResponse grpcResponse = flightGrpcClient.lockSeats(grpcRequest);
        log.info("Inside lockseats method of FlightServiceImpl, flightservice ka response for seatlocking: {}", grpcResponse.getSuccess());
        LockSeatResponseDto response = new LockSeatResponseDto();
        response.setSuccess(grpcResponse.getSuccess());
        response.setMessage(grpcResponse.getMessage());

        return response;
    }

    @Override
    public void updatePaymentStatus(UpdatePaymentStatusRequestDto request) {
        if (request == null) {
            throw new IllegalArgumentException("Update payment status request cannot be null");
        }

        UpdatePaymentStatusRequest grpcRequest = UpdatePaymentStatusRequest.newBuilder()
            .setOrderId(safeString(request.getOrderId()))
            .setPaymentStatus(request.isPaymentStatus())
            .build();

        flightGrpcClient.updatePaymentStatus(grpcRequest);
    }

    private Flight buildGrpcFlight(FlightDto flight) {
        Flight.Builder builder = Flight.newBuilder()
            .setFlightName(safeString(flight.getFlightName()))
            .setSourceName(safeString(flight.getSourceName()))
            .setDestinationName(safeString(flight.getDestinationName()))
            .setPrice(flight.getPrice())
            .setSeatType(safeString(flight.getSeatType()))
            .setAdditionalInfo(safeString(flight.getAdditionalInfo()));

        if (flight.getSchedules() != null) {
            flight.getSchedules().forEach(scheduleDto ->
                builder.addSchedules(buildGrpcSchedule(scheduleDto))
            );
        }

        return builder.build();
    }

    private Schedule buildGrpcSchedule(ScheduleDto scheduleDto) {
        return Schedule.newBuilder()
            .setScheduleId(safeString(scheduleDto.getScheduleId()))
            .setDayOfWeek(scheduleDto.getDayOfWeek())
            .setDepartureTime(safeString(scheduleDto.getDepartureTime()))
            .setArrivalTime(safeString(scheduleDto.getArrivalTime()))
            .setAvailableSeats(scheduleDto.getAvailableSeats())
            .setAvailabilityStatus(scheduleDto.getAvailabilityStatus() != null ?
                scheduleDto.getAvailabilityStatus() : "AVAILABLE")
            .build();
    }

    private String safeString(String value) {
        return value != null ? value : "";
    }
}
