package com.seatOnWheels.seat_on_wheels.service.interfaces;

import com.seatOnWheels.seat_on_wheels.dto.cardtos.SeatConfigRequestDTO;
import com.seatOnWheels.seat_on_wheels.dto.cardtos.SeatConfigResponseDTO;

import java.util.UUID;

public interface SeatConfigService {

    SeatConfigResponseDTO createOrUpdateSeatConfig(SeatConfigRequestDTO configRequest,UUID carId);


    SeatConfigResponseDTO getSeatConfig(UUID carId);
}
