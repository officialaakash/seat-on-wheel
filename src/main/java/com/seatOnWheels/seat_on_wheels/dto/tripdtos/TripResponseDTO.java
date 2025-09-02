package com.seatOnWheels.seat_on_wheels.dto.tripdtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TripResponseDTO {

    private UUID id;

    private UUID tenantId;


    private String pickupCity;
    private String dropCity;

    private String pickupLocation;
    private String dropLocation;

    private LocalDate travelDate;
    private LocalTime travelTime;

    private Double pricePerSeat;
    private Integer availableSeats;

    private UUID carId;
    private String carBrand;
    private String carModel;
    private String vehicleNumber;

    private String ownerName;

    private LocalDateTime createdAt;

    private String createdBy;
}