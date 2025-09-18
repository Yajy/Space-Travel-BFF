package com.example.bff.mapper;

import com.example.bff.dto.order.*;
import com.example.order.v1.grpc.*;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper {

    public CreateOrderRequest toGrpc(CreateOrderRequestDto dto) {
        return CreateOrderRequest.newBuilder()
                .setFlightId(dto.getFlightId())
                .setScheduleId(dto.getScheduleId())
                .setPassengerId(dto.getPassengerId())
                .setNumberOfSeats(dto.getNumberOfSeats())
                .setDepartureDate(dto.getDepartureDate())
                .build();
    }

    public MakePaymentRequest toGrpc(MakePaymentRequestDto dto) {
        return MakePaymentRequest.newBuilder()
                .setFlightId(dto.getFlightId())
                .setOrderId(dto.getOrderId())
                .setPassengerId(dto.getPassengerId())
                .setPaymentMethod(dto.getPaymentMethod())
                .build();
    }

    public MakePaymentResponseDto toDto(MakePaymentResponse grpcResponse) {

        if(!grpcResponse.getSuccess()) {
            return MakePaymentResponseDto.builder()
                    .orderId(grpcResponse.getOrderId())
                    .paymentStatus(grpcResponse.getPaymentStatus())
                    .build();
        }
        return MakePaymentResponseDto.builder()
                .orderId(grpcResponse.getOrderId())
                .flightName(grpcResponse.getFlightName())
                .sourceName(grpcResponse.getSourceName())
                .destinationName(grpcResponse.getDestinationName())
                .price(grpcResponse.getPrice())
                .departureDate(grpcResponse.getDepartureDate())
                .arrivalDate(grpcResponse.getArrivalDate())
                .departureTime(grpcResponse.getDepartureTime())
                .arrivalTime(grpcResponse.getArrivalTime())
                .seatType(grpcResponse.getSeatType())
                .additionalInfo(grpcResponse.getAdditionalInfo())
                .paymentStatus(grpcResponse.getPaymentStatus())
                .build();
    }
}
