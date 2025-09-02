package com.seatOnWheels.seat_on_wheels.service.implementations;

import com.seatOnWheels.seat_on_wheels.config.ModelMapperConfig;
import com.seatOnWheels.seat_on_wheels.dto.cardtos.SeatConfigRequestDTO;
import com.seatOnWheels.seat_on_wheels.dto.cardtos.SeatConfigResponseDTO;
import com.seatOnWheels.seat_on_wheels.entity.Car;
import com.seatOnWheels.seat_on_wheels.entity.SeatConfig;
import com.seatOnWheels.seat_on_wheels.entity.SeatPosition;
import com.seatOnWheels.seat_on_wheels.exception.AccessDeniedException;
import com.seatOnWheels.seat_on_wheels.exception.BadRequestException;
import com.seatOnWheels.seat_on_wheels.exception.ResourceNotFoundException;
import com.seatOnWheels.seat_on_wheels.repository.CarRepository;
import com.seatOnWheels.seat_on_wheels.repository.SeatConfigRepository;
import com.seatOnWheels.seat_on_wheels.service.interfaces.SeatConfigService;
import com.seatOnWheels.seat_on_wheels.tenant.TenantContext;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.UUID;

import static com.seatOnWheels.seat_on_wheels.util.Constants.CAR_ENTITY;
import static com.seatOnWheels.seat_on_wheels.util.Constants.SEAT_CONFIG;


@Service
public class SeatConfigServiceImpl implements SeatConfigService {

    private final CarRepository carRepository;
    private final SeatConfigRepository seatConfigRepository;
    private final ModelMapper modelMapper;

    public SeatConfigServiceImpl(CarRepository carRepository, SeatConfigRepository seatConfigRepository, ModelMapperConfig modelMapper) {
        this.carRepository = carRepository;
        this.seatConfigRepository = seatConfigRepository;
        this.modelMapper = modelMapper.modelMapper();
    }

    @Override
    @Transactional
    public SeatConfigResponseDTO createOrUpdateSeatConfig(SeatConfigRequestDTO configRequest,UUID carId) {

        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new ResourceNotFoundException(CAR_ENTITY, "id", carId));


        if(!TenantContext.getTenantId().equals(car.getTenantId())) {
            throw new AccessDeniedException("You are not authorized to update this car seat config");
        }


        int rowCount = configRequest.getRowCount();
        int columnCount = configRequest.getColumnCount();
        Set<SeatPosition> activeSeats = configRequest.getActiveSeats();

        if (rowCount <= 0 || columnCount <= 0) {
            throw new BadRequestException("Row and column counts must be greater than zero.");
        }

        int totalPassengerSeats = car.getTotalSeats() - 1;
        if (activeSeats.size() != totalPassengerSeats) {
            throw new BadRequestException("Active seats must be exactly " + totalPassengerSeats + " (Total seats - 1 for driver)");
        }


        SeatPosition driverSeat = new SeatPosition("A", columnCount,false);


        if (activeSeats.contains(driverSeat)) {
            throw new BadRequestException("Driver seat " + driverSeat.getSeatCode() + " cannot be selected as a passenger seat.");
        }

        SeatConfig seatConfig = seatConfigRepository.findByCarId(carId)
                .orElseGet(() -> SeatConfig.builder().car(car).build());

        seatConfig.setCar(car);
        seatConfig.setTenantId(TenantContext.getTenantId());
        seatConfig.setRowCount(rowCount);
        seatConfig.setColumnCount(columnCount);
        seatConfig.setDriverSeat(driverSeat);
        seatConfig.setActiveSeats(activeSeats);


        SeatConfig saved = seatConfigRepository.save(seatConfig);
        SeatConfigResponseDTO responseDTO = modelMapper.map(saved, SeatConfigResponseDTO.class);
        responseDTO.setCarId(car.getId());
        return responseDTO;
    }

    @Override
    public SeatConfigResponseDTO getSeatConfig(UUID carId) {
        carRepository.findById(carId)
                .orElseThrow(() -> new ResourceNotFoundException(CAR_ENTITY, "id", carId));

        SeatConfig seatConfig = seatConfigRepository.findByCarId(carId).orElseThrow(
                () -> new ResourceNotFoundException(SEAT_CONFIG, "car id", carId));


        return modelMapper.map(seatConfig,SeatConfigResponseDTO.class);
    }
}
