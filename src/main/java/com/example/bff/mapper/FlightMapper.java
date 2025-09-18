package com.example.bff.mapper;

import com.example.bff.dto.flight.*;
import com.example.bff.dto.order.CreateOrderRequestDto;
import com.example.bff.util.DateUtils;
import com.example.flight.v1.grpc.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class FlightMapper {

    @Autowired
    private DateUtils dateUtils;

    public SearchFlightsResponseDto mapSearchResponse(SearchFlightsResponse grpcResponse) {
        List<FlightDtoResponse> flightDtoResponses = new ArrayList<>();

        for (Flight grpcFlight : grpcResponse.getFlightsList()) {
            FlightDtoResponse dto = new FlightDtoResponse();
            dto.setFlightId(grpcFlight.getFlightId());
            dto.setFlightName(grpcFlight.getFlightName());
            dto.setSourceName(grpcFlight.getSourceName());
            dto.setDestinationName(grpcFlight.getDestinationName());
            dto.setPrice(grpcFlight.getPrice());
            dto.setSeatType(grpcFlight.getSeatType());

            List<ScheduleDtoForResponse> allSchedules = mapSchedules(grpcFlight.getSchedulesList());
            dto.setSchedules(allSchedules);
            flightDtoResponses.add(dto);
        }

        SearchFlightsResponseDto response = new SearchFlightsResponseDto();
        response.setFlights(flightDtoResponses);

        response.setTotalPages(grpcResponse.getTotalPages());
        response.setTotalElements(grpcResponse.getTotalElements());
        response.setCurrentPage(grpcResponse.getPageNumber());
        response.setPageSize(grpcResponse.getPageSize());
        return response;
    }

    public FlightDtoResponse mapFlightDetails(Flight grpcFlight) {
        FlightDtoResponse dto = new FlightDtoResponse();
        dto.setFlightId(grpcFlight.getFlightId());
        dto.setFlightName(grpcFlight.getFlightName());
        dto.setSourceName(grpcFlight.getSourceName());
        dto.setDestinationName(grpcFlight.getDestinationName());
        dto.setPrice(grpcFlight.getPrice());
        dto.setSeatType(grpcFlight.getSeatType());
        dto.setAdditionalInfo(grpcFlight.getAdditionalInfo());

        List<ScheduleDtoForResponse> allSchedules = mapSchedules(grpcFlight.getSchedulesList());
        dto.setSchedules(allSchedules);
        return dto;
    }


    private List<ScheduleDtoForResponse> mapSchedules(List<Schedule> grpcSchedules) {
        List<ScheduleDtoForResponse> schedules = new ArrayList<>();

        for (Schedule grpcSchedule : grpcSchedules) {
            ScheduleDtoForResponse schedule = new ScheduleDtoForResponse();
            schedule.setScheduleId(grpcSchedule.getScheduleId());
            //schedule.setDayOfWeek(grpcSchedule.getDayOfWeek());
            schedule.setDepartureTime(grpcSchedule.getDepartureTime());
            schedule.setArrivalTime(grpcSchedule.getArrivalTime());
            schedule.setAvailableSeats(grpcSchedule.getAvailableSeats());
            schedule.setAvailabilityStatus(grpcSchedule.getAvailabilityStatus());
            schedules.add(schedule);
        }
        return schedules;
    }

    public SearchFlightsRequest mapToSearchRequest(String source, String destination, String departureDate, int pageNumber, int pageSize) {
        SearchFlightsRequest.Builder builder = SearchFlightsRequest.newBuilder()
            .setSourceName(source != null ? source : "")
            .setDestinationName(destination != null ? destination : "")
                .setDepartureDate(departureDate)
                .setPageNumber(pageNumber)
                .setPageSize(pageSize);

        return builder.build();
    }

}
