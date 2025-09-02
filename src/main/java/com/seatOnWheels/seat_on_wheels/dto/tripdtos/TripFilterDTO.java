package com.seatOnWheels.seat_on_wheels.dto.tripdtos;

import lombok.Data;

import java.time.LocalDate;

@Data
public class TripFilterDTO {

    private String pickupCity;
    private String dropCity;
    private LocalDate travelDate;
    private Integer minAvailableSeats;
    private Double minPrice;
    private Double maxPrice;

}
