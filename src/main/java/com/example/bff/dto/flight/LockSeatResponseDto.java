package com.example.bff.dto.flight;

import lombok.Data;

@Data
public class LockSeatResponseDto {
    private boolean success;
    private String message;
}
