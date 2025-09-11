package com.example.bff.service;

import com.example.bff.client.PassengerGrpcClient;
import com.example.bff.dto.auth.LogoutRequestDto;
import com.example.bff.dto.auth.LogoutResponseDto;
import com.example.bff.dto.SigninRequest;
import com.example.bff.dto.SigninResponse;
import com.example.bff.dto.SignupRequest;
import com.example.bff.dto.SignupResponse;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final PassengerGrpcClient passengerGrpcClient;

    public AuthServiceImpl(PassengerGrpcClient passengerGrpcClient) {
        this.passengerGrpcClient = passengerGrpcClient;
    }

    @Override
    public SignupResponse signup(SignupRequest request) {
        return passengerGrpcClient.signup(request);
    }

    @Override
    public SigninResponse signin(SigninRequest request) {
        return passengerGrpcClient.signin(request);
    }

    @Override
    public LogoutResponseDto logout(LogoutRequestDto request) {
        return passengerGrpcClient.logout(request);
    }
}
