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

    public SearchFlightsResponseDto mapSearchResponse(List<Flight> grpcFlights) {
        List<FlightDto> flightDtos = new ArrayList<>();

        for (Flight grpcFlight : grpcFlights) {
            FlightDto dto = new FlightDto();
            dto.setFlightId(grpcFlight.getFlightId());
            dto.setFlightName(grpcFlight.getFlightName());
            dto.setSourceName(grpcFlight.getSourceName());
            dto.setDestinationName(grpcFlight.getDestinationName());
            dto.setPrice(grpcFlight.getPrice());
            dto.setSeatType(grpcFlight.getSeatType());

            List<ScheduleDto> allSchedules = mapSchedules(grpcFlight.getSchedulesList());
            dto.setSchedules(allSchedules);
            flightDtos.add(dto);
        }

        SearchFlightsResponseDto response = new SearchFlightsResponseDto();
        response.setFlights(flightDtos);
        return response;
    }

    public FlightDto mapFlightDetails(Flight grpcFlight) {
        FlightDto dto = new FlightDto();
        dto.setFlightId(grpcFlight.getFlightId());
        dto.setFlightName(grpcFlight.getFlightName());
        dto.setSourceName(grpcFlight.getSourceName());
        dto.setDestinationName(grpcFlight.getDestinationName());
        dto.setPrice(grpcFlight.getPrice());
        dto.setSeatType(grpcFlight.getSeatType());
        dto.setAdditionalInfo(grpcFlight.getAdditionalInfo());

        List<ScheduleDto> allSchedules = mapSchedules(grpcFlight.getSchedulesList());
        dto.setSchedules(allSchedules);
        return dto;
    }


    private List<ScheduleDto> mapSchedules(List<Schedule> grpcSchedules) {
        List<ScheduleDto> schedules = new ArrayList<>();

        for (Schedule grpcSchedule : grpcSchedules) {
            ScheduleDto schedule = new ScheduleDto();
            schedule.setScheduleId(grpcSchedule.getScheduleId());
            schedule.setDayOfWeek(grpcSchedule.getDayOfWeek());
            schedule.setDepartureTime(grpcSchedule.getDepartureTime());
            schedule.setArrivalTime(grpcSchedule.getArrivalTime());
            schedule.setAvailableSeats(grpcSchedule.getAvailableSeats());
            schedule.setAvailabilityStatus(grpcSchedule.getAvailabilityStatus());
            schedules.add(schedule);
        }
        return schedules;
    }

    public SearchFlightsRequest mapToSearchRequest(String source, String destination, String departureDate) {
        SearchFlightsRequest.Builder builder = SearchFlightsRequest.newBuilder()
            .setSourceName(source != null ? source : "")
            .setDestinationName(destination != null ? destination : "")
                .setDepartureDate(departureDate);

        return builder.build();
    }

}
