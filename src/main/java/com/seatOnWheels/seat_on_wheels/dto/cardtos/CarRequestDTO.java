package com.seatOnWheels.seat_on_wheels.dto.cardtos;

import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.util.UUID;

/**
 * DTO to create or update car details.
 */
@Data
public class CarRequestDTO {

    @NotBlank
    @NotNull(message = "Brand name can not be null")
    private String brand;

    @NotBlank
    @NotNull(message = "model can not be null")
    private String model;

    @Column(unique = true,nullable = false)
    private String vehicleNumber;

    @NotNull(message = "total seats can not be null")
    private Integer totalSeats;

    @NotBlank(message = "Please enter mobile no")
    @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be exactly 10 digits")
    private String mobileNo;

}