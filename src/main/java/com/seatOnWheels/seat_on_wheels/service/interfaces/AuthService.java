package com.seatOnWheels.seat_on_wheels.service.interfaces;

import com.seatOnWheels.seat_on_wheels.dto.response.AuthResponseDTO;
import com.seatOnWheels.seat_on_wheels.dto.request.UserLoginRequestDTO;
import com.seatOnWheels.seat_on_wheels.dto.request.UserSignupRequestDTO;
import com.seatOnWheels.seat_on_wheels.enums.UserRole;

/**
 * Service interface for handling authentication operations
 * such as user registration and login.
 */
public interface AuthService {

    /**
     * Registers a new user in the system.
     *
     * @param signupRequestDTO the user registration data
     * @return a success message if the user is registered successfully
     * @throws RuntimeException if the email is already in use
     */
    String register(UserSignupRequestDTO signupRequestDTO, UserRole role);

    /**
     * Authenticates a user and returns a JWT token upon success.
     *
     * @param loginRequestDTO the login credentials (email & password)
     * @return AuthResponseDTO containing the JWT token, user role, user ID, and name
     * @throws org.springframework.security.authentication.BadCredentialsException if credentials are invalid
     */
    AuthResponseDTO login(UserLoginRequestDTO loginRequestDTO,UserRole role);
}

