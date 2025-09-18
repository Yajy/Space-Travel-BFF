package com.example.bff.controller;

import com.example.bff.dto.auth.LogoutRequestDto;
import com.example.bff.dto.auth.LogoutResponseDto;
import com.example.bff.dto.SigninRequest;
import com.example.bff.dto.SigninResponse;
import com.example.bff.dto.SignupRequest;
import com.example.bff.dto.SignupResponse;
import com.example.bff.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }
        // go through the old PRs

    @PostMapping("/signup")
    public ResponseEntity<SignupResponse> signup(@RequestBody SignupRequest request) {
        return ResponseEntity.ok(authService.signup(request));
    }

    @PostMapping("/signin")
    public ResponseEntity<SigninResponse> signin(@RequestBody SigninRequest request) {
        return ResponseEntity.ok(authService.signin(request));
    }

    @PostMapping("/logout")
    public ResponseEntity<LogoutResponseDto> logout(@RequestBody LogoutRequestDto request) {
        return ResponseEntity.ok(authService.logout(request));
    }
}
