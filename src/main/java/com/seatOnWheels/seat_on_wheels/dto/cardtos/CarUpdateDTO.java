package com.seatOnWheels.seat_on_wheels.dto.cardtos;


import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class CarUpdateDTO {

    @NotBlank
    private String brand;

    @NotBlank
    private String model;

    @Column(unique = true)
    private String vehicleNumber;


    private Integer totalSeats;

    @NotBlank(message = "Please enter mobile no")
    @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be exactly 10 digits")
    private String mobileNo;
}
