package com.example.bff.service;

import com.example.bff.client.OrderGrpcClient;
import com.example.bff.dto.order.*;
import com.example.bff.dto.flight.LockSeatResponseDto;
import com.example.bff.mapper.OrderMapper;
import com.example.flight.v1.grpc.UpdatePaymentStatusRequest;
import com.example.order.v1.grpc.MakePaymentRequest;
import com.example.order.v1.grpc.MakePaymentResponse;
import com.example.order.v1.grpc.CreateOrderRequest;
import com.example.order.v1.grpc.CreateOrderResponse;
import com.example.flight.v1.grpc.LockSeatsRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import io.grpc.StatusRuntimeException;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {

    private final OrderGrpcClient orderGrpcClient;
    private final OrderMapper orderMapper;
    private final FlightService flightService;

    @Override
    public MakePaymentResponseDto makePayment(MakePaymentRequestDto request) {
        if (request == null) {
            throw new IllegalArgumentException("Payment request cannot be null");
        }

        log.info("Processing payment for passenger: {} and flight: {}",
                request.getPassengerId(), request.getFlightId());

        try {
            MakePaymentRequest grpcRequest = orderMapper.toGrpc(request);
            MakePaymentResponse grpcResponse = orderGrpcClient.makePayment(grpcRequest);

            if (grpcResponse == null) {
                throw new RuntimeException("Order service returned null response");
            }

            MakePaymentResponseDto response = orderMapper.toDto(grpcResponse);

            log.info("Payment processed successfully. Order ID: {}, Status: {}",
                    response.getOrderId(), response.getPaymentStatus());

            return response;
        } catch (StatusRuntimeException e) {
            log.error("gRPC error processing payment for passenger: {} and flight: {}. Status: {}, Description: {}",
                    request.getPassengerId(), request.getFlightId(), e.getStatus().getCode(), e.getStatus().getDescription());
            throw new RuntimeException("Order service unavailable: " + e.getStatus().getDescription(), e);
        } catch (Exception e) {
            log.error("Error processing payment for passenger: {} and flight: {}. Error: {}",
                    request.getPassengerId(), request.getFlightId(), e.getMessage());
            throw e;
        }
    }

    @Override
    public ProceedToPayResponseDto proceedToPay(ProceedToPayRequestDto request) {
        if (request == null) {
            throw new IllegalArgumentException("Proceed to pay request cannot be null");
        }

        log.info("Processing proceed to pay for passenger: {} and flight: {}",
                request.getPassengerId(), request.getFlightId());

        try {
            CreateOrderRequestDto createOrderRequest = CreateOrderRequestDto.builder()
                    .flightId(request.getFlightId())
                    .scheduleId(request.getScheduleId())
                    .passengerId(request.getPassengerId())
                    .numberOfSeats(request.getNumberOfSeats())
                    .departureDate(request.getDepartureDate())
                    .build();

            CreateOrderRequest grpcRequest = orderMapper.toGrpc(createOrderRequest);
            CreateOrderResponse orderResponse = orderGrpcClient.createOrder(grpcRequest);

            log.info("Create Order response success: {}, message: {}",
                    orderResponse.getSuccess(), orderResponse.getMessage());

            if (!orderResponse.getSuccess()) {
                log.error("Failed to create order: {}", orderResponse.getMessage());
                return ProceedToPayResponseDto.builder()
                        .message("Failed to create order: " + orderResponse.getMessage())
                        .seatLocked(false)
                        .build();
            }

            String orderId = orderResponse.getOrderId();
            log.info("Order created successfully with ID: {}", orderId);

            try {
                log.info("trying to call lockseat in flight service");
                LockSeatsRequest lockSeatsRequest = LockSeatsRequest.newBuilder()
                        .setScheduleId(request.getScheduleId())
                        .setSeatsToLock(request.getNumberOfSeats())
                        .setOrderId(orderId)
                        .setFlightId(request.getFlightId())
                        .build();

                log.info("builder created!");

                LockSeatResponseDto lockSeatResponse = flightService.lockSeats(lockSeatsRequest);

                log.info("Lock Seat Response is : {}", lockSeatResponse.isSuccess());

                if(lockSeatResponse.isSuccess()) {
                    log.info("Returning proceed to pay with success");
                    return ProceedToPayResponseDto.builder()
                            .orderId(orderId)
                            .flightId(request.getFlightId())
                            .scheduleId(request.getScheduleId())
                            .passengerId(request.getPassengerId())
                            .numberOfSeats(request.getNumberOfSeats())
                            .destinationName(orderResponse.getDestinationName())
                            .sourceName(orderResponse.getSourceName())
                            .departureDate(orderResponse.getDepartureDate())
                            .arrivalDate(orderResponse.getArrivalDate())
                            .departureTime(orderResponse.getDepartureTime())
                            .arrivalTime(orderResponse.getArrivalTime())
                            .totalAmount(orderResponse.getTotalAmount()+"")
                            .seatLocked(true)
                            .success(true)
                            .message("SeatLocked and message from order service is : "+orderResponse.getMessage())
                            .build();

                } else {
                    log.info("Returning proceed to pay with failure in locking seats");
                    return ProceedToPayResponseDto.builder()
                            .success(lockSeatResponse.isSuccess())
                            .message(lockSeatResponse.getMessage())
                            .build();
                }



            } catch (Exception e) {
                log.error("Error locking seats for order {}: {}", orderId, e.getMessage());
                return ProceedToPayResponseDto.builder()
                        .orderId(orderId)
                        .success(false)
                        .message("Order created but failed to lock seats: " + e.getMessage())
                        .seatLocked(false)
                        .build();
            }

        } catch (StatusRuntimeException e) {
            log.error("gRPC error in proceedToPay for passenger: {} and flight: {}. Status: {}, Description: {}",
                    request.getPassengerId(), request.getFlightId(), e.getStatus().getCode(), e.getStatus().getDescription());

            return ProceedToPayResponseDto.builder()
                    .success(false)
                    .message("Order service unavailable: " + e.getStatus().getDescription())
                    .seatLocked(false)
                    .build();
        } catch (Exception e) {
            log.error("Error processing proceed to pay for passenger: {} and flight: {}. Error: {}",
                    request.getPassengerId(), request.getFlightId(), e.getMessage(), e);

            return ProceedToPayResponseDto.builder()
                    .success(false)
                    .message("An unexpected error occurred: " + e.getMessage())
                    .seatLocked(false)
                    .build();
        }
    }
}
