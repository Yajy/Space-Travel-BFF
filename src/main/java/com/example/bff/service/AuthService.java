package com.example.bff.service;

import com.example.bff.dto.auth.LogoutRequestDto;
import com.example.bff.dto.auth.LogoutResponseDto;
import com.example.bff.dto.SigninRequest;
import com.example.bff.dto.SigninResponse;
import com.example.bff.dto.SignupRequest;
import com.example.bff.dto.SignupResponse;

public interface AuthService {
    SignupResponse signup(SignupRequest request);
    SigninResponse signin(SigninRequest request);
    LogoutResponseDto logout(LogoutRequestDto request);
}
