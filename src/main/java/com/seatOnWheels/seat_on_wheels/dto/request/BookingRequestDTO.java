package com.seatOnWheels.seat_on_wheels.dto.request;

import com.seatOnWheels.seat_on_wheels.entity.Passenger;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.security.core.parameters.P;

import java.util.List;
import java.util.UUID;

/**
 * DTO to book a seat on a ride.
 */
@Data
public class BookingRequestDTO {

    @NotNull
    private UUID tripId;

    @NotEmpty
    private List<PassengerRequestDTO> passengers;
}
