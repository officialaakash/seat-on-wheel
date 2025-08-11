package com.seatOnWheels.seat_on_wheels.service.interfaces;

import com.seatOnWheels.seat_on_wheels.dto.response.PaginatedResponseDTO;
import com.seatOnWheels.seat_on_wheels.dto.request.TripRequestDTO;
import com.seatOnWheels.seat_on_wheels.dto.response.TripResponseDTO;
import com.seatOnWheels.seat_on_wheels.security.CustomUserDetails;
import org.springframework.stereotype.Service;

import java.util.UUID;


public interface TripService {

    TripResponseDTO createTrip(TripRequestDTO tripRequestDTO, CustomUserDetails customUserDetails);

    PaginatedResponseDTO<TripResponseDTO> getTrips(Integer pageNumber, Integer pageSize, String sortBy);

    PaginatedResponseDTO<TripResponseDTO> getTripsById(Integer pageNumber, Integer pageSize, String sortBy, UUID customerId);

}
