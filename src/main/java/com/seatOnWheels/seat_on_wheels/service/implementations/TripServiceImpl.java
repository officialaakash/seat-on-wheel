package com.seatOnWheels.seat_on_wheels.service.implementations;

import com.seatOnWheels.seat_on_wheels.config.ModelMapperConfig;
import com.seatOnWheels.seat_on_wheels.dto.response.PaginatedResponseDTO;
import com.seatOnWheels.seat_on_wheels.dto.request.TripRequestDTO;
import com.seatOnWheels.seat_on_wheels.dto.response.TripResponseDTO;
import com.seatOnWheels.seat_on_wheels.entity.Car;
import com.seatOnWheels.seat_on_wheels.entity.Trip;
import com.seatOnWheels.seat_on_wheels.exception.ResourceNotFoundException;
import com.seatOnWheels.seat_on_wheels.repository.CarRepository;
import com.seatOnWheels.seat_on_wheels.repository.OwnerRepository;
import com.seatOnWheels.seat_on_wheels.repository.TripRepository;
import com.seatOnWheels.seat_on_wheels.security.CustomUserDetails;
import com.seatOnWheels.seat_on_wheels.service.interfaces.TripService;
import com.seatOnWheels.seat_on_wheels.tenant.TenantContext;
import com.seatOnWheels.seat_on_wheels.util.PaginationUtil;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

import static com.seatOnWheels.seat_on_wheels.util.Constants.*;

@Service
public class TripServiceImpl implements TripService {


    private final CarRepository carRepository;
    private final OwnerRepository ownerRepository;
    private final ModelMapper modelMapper;
    private final  TripRepository tripRepository;

    public TripServiceImpl(ModelMapperConfig modelMapper,CarRepository carRepository,OwnerRepository ownerRepository,TripRepository tripRepository) {
        this.modelMapper = modelMapper.modelMapper();
        this.carRepository = carRepository;
        this.ownerRepository = ownerRepository;
        this.tripRepository = tripRepository;
    }


    @Override
    @Transactional
    public TripResponseDTO createTrip(TripRequestDTO tripRequestDTO, CustomUserDetails customUserDetails) {
        Car car = carRepository.findById(tripRequestDTO.getCarId()).orElseThrow(()->new ResourceNotFoundException(CAR_ENTITY,"id",tripRequestDTO.getCarId()));
        Trip trip = modelMapper.map(tripRequestDTO,Trip.class);
        trip.setCar(car);
        trip.setTenantId(TenantContext.getTenantId());
        Trip savedTrip = tripRepository.save(trip);
        TripResponseDTO dto = modelMapper.map(savedTrip, TripResponseDTO.class);
        dto.setOwnerName(customUserDetails.getName());
        return dto;
    }

    @Override
    public PaginatedResponseDTO<TripResponseDTO> getTrips(Integer pageNumber, Integer pageSize, String sortBy) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by(sortBy));

        Page<Trip> tripPage = tripRepository.findAll(pageable);

        List<TripResponseDTO> data = tripPage.getContent().stream().map(trip -> modelMapper.map(trip, TripResponseDTO.class)).toList();
        return PaginationUtil.createPaginatedResponse(tripPage,data);

    }

    @Override
    public PaginatedResponseDTO<TripResponseDTO> getTripsById(Integer pageNumber, Integer pageSize, String sortBy, UUID id) {
        ownerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(OWNER_ROLE, "id", id));

        List<UUID> carIds = carRepository.findByOwnerId(id).stream()
                .map(Car::getId)
                .toList();

        if (carIds.isEmpty()) {
            return PaginationUtil.emptyResponse();
        }

        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by(sortBy));

        Page<Trip> tripPage = tripRepository.findByCarIdIn(carIds, pageable);

        List<TripResponseDTO> data = tripPage.getContent().stream()
                .map(trip -> {
                    TripResponseDTO dto = modelMapper.map(trip, TripResponseDTO.class);
                    dto.setCarBrand(trip.getCar().getBrand());
                    dto.setCarModel(trip.getCar().getModel());
                    dto.setVehicleNumber(trip.getCar().getVehicleNumber());
                    dto.setOwnerName(trip.getCar().getOwner().getName());
                    return dto;
                }).toList();

        return PaginationUtil.createPaginatedResponse(tripPage, data);
    }

}

