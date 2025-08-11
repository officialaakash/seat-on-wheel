package com.seatOnWheels.seat_on_wheels.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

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

    private String brand;

    private String model;

    private String vehicleNumber;

    private Integer totalSeats;

    private String mobileNo;

    private UUID tenantId;

    private String ownerName;
}