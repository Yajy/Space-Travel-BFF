package com.example.bff.service;

import com.example.bff.dto.order.*;

public interface OrderService {
    MakePaymentResponseDto makePayment(MakePaymentRequestDto request);
    ProceedToPayResponseDto proceedToPay(ProceedToPayRequestDto request);
}
