package com.example.bff.controller;

import com.example.bff.dto.order.*;
import com.example.bff.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "http://localhost:5173")
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/proceed")
    public ResponseEntity<ProceedToPayResponseDto> proceedToPay(@Valid @RequestBody ProceedToPayRequestDto request) {
        log.info("Proceed to pay request for passenger: {} and schedule: {}",
                request.getPassengerId(), request.getScheduleId());

        ProceedToPayResponseDto response = orderService.proceedToPay(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/payment")
    public ResponseEntity<MakePaymentResponseDto> makePayment(@Valid @RequestBody MakePaymentRequestDto request) {
        log.info("Received payment request for passenger: {} and flight: {}",
                request.getPassengerId(), request.getFlightId());

        MakePaymentResponseDto response = orderService.makePayment(request);

        return ResponseEntity.ok(response);
    }
}
