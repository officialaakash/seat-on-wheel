package com.seatOnWheels.seat_on_wheels.dto.authdtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * DTO for user signup request.
 */
@Data
public class UserSignupRequestDTO {

    @NotBlank
    private String name;

    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String mobNo;

    @NotBlank
    private String password;

}