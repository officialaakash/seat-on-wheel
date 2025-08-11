package com.seatOnWheels.seat_on_wheels.dto.request;

import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import lombok.Data;

/**
 * DTO to create or update car details.
 */
@Data
public class CarRequestDTO {

    @NotBlank
    private String brand;

    @NotBlank
    private String model;

    @Column(unique = true,nullable = false)
    private String vehicleNumber;

    @NotNull
    private Integer totalSeats;

    @NotBlank(message = "Please enter mobile no")
    @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be exactly 10 digits")
    private String mobileNo;

}