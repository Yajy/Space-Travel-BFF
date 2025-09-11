package com.example.bff.dto.flight;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LockSeatRequestDto {
    private String flightId;
    private String scheduleId;
    private int seatsToLock;
    private String orderId;

}
