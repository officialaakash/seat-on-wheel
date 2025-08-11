package com.seatOnWheels.seat_on_wheels.service.interfaces;

import com.seatOnWheels.seat_on_wheels.dto.request.CarRequestDTO;
import com.seatOnWheels.seat_on_wheels.dto.response.CarResponseDTO;
import com.seatOnWheels.seat_on_wheels.dto.response.PaginatedResponseDTO;

import java.util.UUID;

public interface CarService {

    CarResponseDTO addCar(CarRequestDTO carRequestDTO, UUID ownerId);

    PaginatedResponseDTO<CarResponseDTO> getCars(Integer pageNumber, Integer pageSize, String sortBy);

    PaginatedResponseDTO<CarResponseDTO> getCarsByOwner(Integer pageNumber, Integer pageSize, String sortBy,UUID ownerId);

}