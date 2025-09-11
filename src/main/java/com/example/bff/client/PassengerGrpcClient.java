package com.example.bff.client;

import com.example.bff.dto.auth.LogoutRequestDto;
import com.example.bff.dto.auth.LogoutResponseDto;
import com.example.bff.dto.SigninRequest;
import com.example.bff.dto.SigninResponse;
import com.example.bff.dto.SignupRequest;
import com.example.bff.dto.SignupResponse;
import com.example.bff.mapper.PassengerMapper;
import com.example.passenger.v1.grpc.*;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Component;
import io.grpc.StatusRuntimeException;

@Component
public class PassengerGrpcClient {

    @GrpcClient("passenger")
    private PassengerServiceGrpc.PassengerServiceBlockingStub passengerStub;

    private final PassengerMapper mapper;

    public PassengerGrpcClient(PassengerMapper mapper) {
        this.mapper = mapper;
    }

    public SignupResponse signup(SignupRequest request) {
        try {
            CreatePassengerResponse grpcResponse = passengerStub.createPassenger(mapper.toGrpc(request));
            return mapper.toDto(grpcResponse);
        } catch (StatusRuntimeException e) {
            throw e;
        }
    }

    public SigninResponse signin(SigninRequest request) {
        try {
            AuthenticatePassengerResponse grpcResponse = passengerStub.authenticatePassenger(mapper.toGrpc(request));
            return mapper.toDto(grpcResponse);
        } catch (StatusRuntimeException e) {
            throw e;
        }
    }

    public LogoutResponseDto logout(LogoutRequestDto request) {
        try {
            com.example.passenger.v1.grpc.LogoutResponse grpcResponse = passengerStub.logoutPassenger(mapper.toGrpc(request));
            return mapper.toDto(grpcResponse);
        } catch (StatusRuntimeException e) {
            throw e;
        }
    }
}
