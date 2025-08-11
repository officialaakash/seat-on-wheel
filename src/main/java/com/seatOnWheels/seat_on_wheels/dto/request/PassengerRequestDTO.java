package com.seatOnWheels.seat_on_wheels.dto.request;

import com.seatOnWheels.seat_on_wheels.entity.SeatPosition;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PassengerRequestDTO {

    @NotBlank(message = "Passenger name is required")
    private String name;

    @NotNull(message = "Age is required")
    @Min(value = 0, message = "Age cannot be negative")
    private Integer age;

    private String gender;

    @NotNull(message = "Seat is required")
    private SeatPosition seat;
}

