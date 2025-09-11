package com.example.bff.client;

import com.example.order.v1.grpc.MakePaymentRequest;
import com.example.order.v1.grpc.MakePaymentResponse;
import com.example.order.v1.grpc.CreateOrderRequest;
import com.example.order.v1.grpc.CreateOrderResponse;
import com.example.order.v1.grpc.OrderServiceGrpc;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Component;
import io.grpc.StatusRuntimeException;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class OrderGrpcClient {

    @GrpcClient("order")
    private OrderServiceGrpc.OrderServiceBlockingStub orderStub;

    public CreateOrderResponse createOrder(CreateOrderRequest request) {
        try {
            log.info("Sending CreateOrder request to order service: flightId={}, passengerId={}",
                    request.getFlightId(), request.getPassengerId());

            CreateOrderResponse response = orderStub.createOrder(request);

            log.info("Received CreateOrder response: orderId={}, success={}",
                    response.getOrderId(), response.getSuccess());

            return response;
        } catch (StatusRuntimeException e) {
            log.error("gRPC error in createOrder: status={}, description={}",
                    e.getStatus().getCode(), e.getStatus().getDescription());
            throw e;
        } catch (Exception e) {
            log.error("Unexpected error in createOrder: {}", e.getMessage(), e);
            throw new RuntimeException("Order service communication failed", e);
        }
    }

    public MakePaymentResponse makePayment(MakePaymentRequest request) {
        try {
            log.info("Sending MakePayment request to order service: flightId={}, passengerId={}",
                    request.getFlightId(), request.getPassengerId());

            MakePaymentResponse response = orderStub.makePayment(request);

            log.info("Received MakePayment response: orderId={}, success={}",
                    response.getOrderId(), response.getSuccess());

            return response;
        } catch (StatusRuntimeException e) {
            log.error("gRPC error in makePayment: status={}, description={}",
                    e.getStatus().getCode(), e.getStatus().getDescription());
            throw e;
        } catch (Exception e) {
            log.error("Unexpected error in makePayment: {}", e.getMessage(), e);
            throw new RuntimeException("Order service communication failed", e);
        }
    }
}
