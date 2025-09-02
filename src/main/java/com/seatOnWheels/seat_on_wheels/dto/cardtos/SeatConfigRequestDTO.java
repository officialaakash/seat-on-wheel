package com.seatOnWheels.seat_on_wheels.dto.cardtos;

import com.seatOnWheels.seat_on_wheels.entity.SeatPosition;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.Set;

@Data
public class SeatConfigRequestDTO {

    @Min(value = 1, message = "Row count must be at least 1")
    private int rowCount;

    @Min(value = 1, message = "Column count must be at least 1")
    private int columnCount;

    @NotNull(message = "Active seats cannot be null")
    @Size(min = 1, message = "There must be at least one active seat")
    private Set<SeatPosition> activeSeats;
}
