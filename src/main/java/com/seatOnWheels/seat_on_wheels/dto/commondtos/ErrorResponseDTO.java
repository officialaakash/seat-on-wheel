package com.seatOnWheels.seat_on_wheels.dto.commondtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponseDTO {

    private int statusCode;

    private String message;

    private Object details;

    private LocalDateTime timestamp;
}
