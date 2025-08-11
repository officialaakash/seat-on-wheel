package com.seatOnWheels.seat_on_wheels.dto.request;

import com.seatOnWheels.seat_on_wheels.entity.SeatPosition;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Data
public class SeatConfigRequestDTO {

    @NotNull(message = "Car ID cannot be null")
    private UUID carId;

    @Min(value = 1, message = "Row count must be at least 1")
    private int rowCount;

    @Min(value = 1, message = "Column count must be at least 1")
    private int columnCount;

    @NotNull(message = "Active seats cannot be null")
    @Size(min = 1, message = "There must be at least one active seat")
    private Set<SeatPosition> activeSeats;
}
