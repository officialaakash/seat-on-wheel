package com.seatOnWheels.seat_on_wheels.dto.tripdtos;



import com.fasterxml.jackson.annotation.JsonFormat;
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

    @NotNull(message = "Car ID is required")
    private UUID carId;

    @NotBlank(message = "Pickup city is required")
    private String pickupCity;

    @NotBlank(message = "Drop city is required")
    private String dropCity;

    @NotBlank(message = "Pickup location is required")
    private String pickupLocation;

    @NotBlank(message = "Drop location is required")
    private String dropLocation;

    @NotNull(message = "Travel date is required")
    @FutureOrPresent(message = "Travel date must be today or in the future")
    private LocalDate travelDate;

    @NotNull(message = "Travel time is required")
    private LocalTime travelTime;

    @NotNull(message = "Available seats is required")
    @Min(value = 1, message = "At least 1 seat must be available")
    private Integer availableSeats;

    @NotNull(message = "Price per seat is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price per seat must be greater than 0")
    private Double pricePerSeat;
}
