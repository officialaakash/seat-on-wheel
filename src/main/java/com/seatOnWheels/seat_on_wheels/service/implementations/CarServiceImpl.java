package com.seatOnWheels.seat_on_wheels.service.implementations;

import com.seatOnWheels.seat_on_wheels.config.ModelMapperConfig;
import com.seatOnWheels.seat_on_wheels.dto.cardtos.CarRequestDTO;
import com.seatOnWheels.seat_on_wheels.dto.cardtos.CarResponseDTO;
import com.seatOnWheels.seat_on_wheels.dto.cardtos.CarUpdateDTO;
import com.seatOnWheels.seat_on_wheels.dto.commondtos.PaginatedResponseDTO;
import com.seatOnWheels.seat_on_wheels.entity.Car;
import com.seatOnWheels.seat_on_wheels.entity.Owner;
import com.seatOnWheels.seat_on_wheels.exception.AccessDeniedException;
import com.seatOnWheels.seat_on_wheels.exception.DuplicateResourceException;
import com.seatOnWheels.seat_on_wheels.exception.ResourceNotFoundException;
import com.seatOnWheels.seat_on_wheels.repository.CarRepository;
import com.seatOnWheels.seat_on_wheels.repository.OwnerRepository;
import com.seatOnWheels.seat_on_wheels.service.interfaces.CarService;
import com.seatOnWheels.seat_on_wheels.tenant.TenantContext;
import com.seatOnWheels.seat_on_wheels.util.PaginationUtil;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

import static com.seatOnWheels.seat_on_wheels.util.Constants.CAR_ENTITY;
import static com.seatOnWheels.seat_on_wheels.util.Constants.OWNER_ROLE;

@Service
public class CarServiceImpl implements CarService {

    private final CarRepository carRepository;
    private final OwnerRepository ownerRepository;
    private final ModelMapper modelMapper;

    public CarServiceImpl(ModelMapperConfig modelMapper,CarRepository carRepository,OwnerRepository ownerRepository) {
        this.modelMapper = modelMapper.modelMapper();
        this.ownerRepository = ownerRepository;
        this.carRepository = carRepository;
    }


    @Override
    @Transactional
    public CarResponseDTO addCar(CarRequestDTO carRequestDTO, UUID ownerId) {
        Owner owner = ownerRepository.findById(ownerId).orElseThrow(() -> new ResourceNotFoundException(OWNER_ROLE,"id",ownerId));
        if (carRepository.existsByVehicleNumber(carRequestDTO.getVehicleNumber())) {
            throw new DuplicateResourceException(carRequestDTO.getVehicleNumber());
        }
        Car car = modelMapper.map(carRequestDTO,Car.class);
        car.setOwner(owner);
        car.setTenantId(TenantContext.getTenantId());

        Car savedCar = carRepository.save(car);
        CarResponseDTO dto = modelMapper.map(savedCar, CarResponseDTO.class);
        dto.setOwnerName(owner.getName());
        return dto;
    }

    @Override
    public PaginatedResponseDTO<CarResponseDTO> getCars(Integer pageNumber, Integer pageSize, String sortBy) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by(sortBy));

        Page<Car> carPage = carRepository.findAll(pageable);

        List<CarResponseDTO> data = carPage.getContent().stream().map(car->modelMapper.map(car, CarResponseDTO.class)).toList();
        return PaginationUtil.createPaginatedResponse(carPage,data);

    }


    @Override
    public PaginatedResponseDTO<CarResponseDTO> getCarsByOwner(Integer pageNumber, Integer pageSize, String sortBy,UUID tenantId) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by(sortBy));

        ownerRepository.findByTenantId(tenantId).orElseThrow(()->new ResourceNotFoundException(OWNER_ROLE,"tenant id",tenantId));

        Page<Car> carPage = carRepository.findByTenantId(tenantId,pageable);
        List<CarResponseDTO> data =  carPage.getContent().stream().map(car->modelMapper.map(car, CarResponseDTO.class)).toList();
        return PaginationUtil.createPaginatedResponse(carPage, data);
    }

    @Override
    public CarResponseDTO getCarDetails(UUID carId) {
        Car car = carRepository.findById(carId).orElseThrow(()-> new ResourceNotFoundException(CAR_ENTITY,"id",carId));
        return modelMapper.map(car,CarResponseDTO.class);
    }

    @Transactional
    @Override
    public String updateCar(CarUpdateDTO carUpdateDTO, UUID carId) {
        Car car = carRepository.findById(carId).orElseThrow(()-> new ResourceNotFoundException(CAR_ENTITY,"id",carId));

        if(!TenantContext.getTenantId().equals(car.getTenantId())) {
            throw new AccessDeniedException("You are not authorized to update this car");
        }

        BeanUtils.copyProperties(carUpdateDTO,car);
        carRepository.save(car);

        return "Car updated successfully";
    }
}
