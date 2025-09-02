package com.seatOnWheels.seat_on_wheels.dto.userdtos;

import com.seatOnWheels.seat_on_wheels.enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

/**
 * DTO for user response after signup or fetching profile.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OwnerResponseDTO {
    private UUID id;
    private String name;
    private String email;
    private UserRole role;
    private UUID tenantId;
}