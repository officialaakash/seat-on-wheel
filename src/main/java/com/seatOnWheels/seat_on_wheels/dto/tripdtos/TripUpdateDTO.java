package com.seatOnWheels.seat_on_wheels.dto.tripdtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * DTO to update trip details.
 * Fields are optional to allow partial updates.
 */
@Data
public class TripUpdateDTO {

    @Size(min = 1, message = "Pickup city cannot be empty")
    private String pickupCity;

    @Size(min = 1, message = "Drop city cannot be empty")
    private String dropCity;

    @Size(min = 1, message = "Pickup location cannot be empty")
    private String pickupLocation;

    @Size(min = 1, message = "Drop location cannot be empty")
    private String dropLocation;

    @FutureOrPresent(message = "Travel date must be today or in the future")
    private LocalDate travelDate;

    private LocalTime travelTime;

    @Min(value = 1, message = "At least 1 seat must be available")
    private Integer availableSeats;

    @DecimalMin(value = "0.0", inclusive = false, message = "Price per seat must be greater than 0")
    private Double pricePerSeat;
}

