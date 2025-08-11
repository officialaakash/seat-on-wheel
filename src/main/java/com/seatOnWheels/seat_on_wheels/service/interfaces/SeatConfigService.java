package com.seatOnWheels.seat_on_wheels.service.interfaces;

import com.seatOnWheels.seat_on_wheels.dto.request.SeatConfigRequestDTO;
import com.seatOnWheels.seat_on_wheels.dto.response.SeatConfigResponseDTO;

import java.util.UUID;

public interface SeatConfigService {

    SeatConfigResponseDTO createOrUpdateSeatConfig(SeatConfigRequestDTO configRequest);


    SeatConfigResponseDTO getSeatConfig(UUID carId);
}
