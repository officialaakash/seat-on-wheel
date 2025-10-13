package com.seatOnWheels.seat_on_wheels.dto.cardtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * DTO for returning car details.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CarResponseDTO {

    private UUID id;

    private UUID ownerId;

    private UUID tenantId;

    private String brand;

    private String model;

    private String vehicleNumber;

    private Integer totalSeats;

    private SeatConfigResponseDTO seatConfiguration;

    private String mobileNo;

    private String ownerName;

    private LocalDateTime createdAt;

    private String createdBy;
}