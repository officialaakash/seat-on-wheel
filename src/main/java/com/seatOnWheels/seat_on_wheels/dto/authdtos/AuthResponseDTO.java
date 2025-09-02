package com.seatOnWheels.seat_on_wheels.dto.authdtos;


import com.seatOnWheels.seat_on_wheels.enums.UserRole;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class AuthResponseDTO {
    private String token;
    private UUID userId;
    private String name;
    private UserRole role;
    private UUID tenantId;
}
