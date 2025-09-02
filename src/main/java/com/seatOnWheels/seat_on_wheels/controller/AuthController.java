package com.seatOnWheels.seat_on_wheels.controller;

import com.seatOnWheels.seat_on_wheels.dto.authdtos.AuthResponseDTO;
import com.seatOnWheels.seat_on_wheels.dto.authdtos.UserLoginRequestDTO;
import com.seatOnWheels.seat_on_wheels.dto.authdtos.UserSignupRequestDTO;
import com.seatOnWheels.seat_on_wheels.enums.UserRole;
import com.seatOnWheels.seat_on_wheels.service.interfaces.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup/{role}")
    public ResponseEntity<?> signup(@RequestBody UserSignupRequestDTO dto,
    @PathVariable("role") UserRole role ) {
        return ResponseEntity.ok(authService.register(dto,role));
    }

    @PostMapping("/login/{role}")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody UserLoginRequestDTO dto,
                                                 @PathVariable("role") UserRole role) {
        return ResponseEntity.ok(authService.login(dto,role));
    }
}
