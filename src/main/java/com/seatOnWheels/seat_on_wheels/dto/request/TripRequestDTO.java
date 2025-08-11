package com.seatOnWheels.seat_on_wheels.dto.request;



import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

/**
 * DTO to create a trip posting using a car.
 */
@Data
public class TripRequestDTO {

    @NotNull
    private UUID carId;

    @NotBlank
    private String pickupCity;

    @NotBlank String dropCity;

    @NotBlank
    private String pickupLocation;

    @NotBlank
    private String dropLocation;

    @NotNull
    private LocalDate travelDate;

    @NotNull
    private LocalTime travelTime;

    @NotNull
    @Min(1)
    private Integer availableSeats;

    @NotNull
    private Double pricePerSeat;
}
