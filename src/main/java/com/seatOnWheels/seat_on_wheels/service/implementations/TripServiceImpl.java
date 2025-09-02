package com.seatOnWheels.seat_on_wheels.service.implementations;

import com.seatOnWheels.seat_on_wheels.config.ModelMapperConfig;
import com.seatOnWheels.seat_on_wheels.dto.tripdtos.TripFilterDTO;
import com.seatOnWheels.seat_on_wheels.dto.commondtos.PaginatedResponseDTO;
import com.seatOnWheels.seat_on_wheels.dto.tripdtos.TripRequestDTO;
import com.seatOnWheels.seat_on_wheels.dto.tripdtos.TripResponseDTO;
import com.seatOnWheels.seat_on_wheels.dto.tripdtos.TripUpdateDTO;
import com.seatOnWheels.seat_on_wheels.entity.Car;
import com.seatOnWheels.seat_on_wheels.entity.Trip;
import com.seatOnWheels.seat_on_wheels.exception.AccessDeniedException;
import com.seatOnWheels.seat_on_wheels.exception.ResourceNotFoundException;
import com.seatOnWheels.seat_on_wheels.repository.CarRepository;
import com.seatOnWheels.seat_on_wheels.repository.CustomerRepository;
import com.seatOnWheels.seat_on_wheels.repository.OwnerRepository;
import com.seatOnWheels.seat_on_wheels.repository.TripRepository;
import com.seatOnWheels.seat_on_wheels.security.CustomUserDetails;
import com.seatOnWheels.seat_on_wheels.service.interfaces.TripService;
import com.seatOnWheels.seat_on_wheels.specifications.TripSpecifications;
import com.seatOnWheels.seat_on_wheels.tenant.TenantContext;
import com.seatOnWheels.seat_on_wheels.util.BeanCopyUtils;
import com.seatOnWheels.seat_on_wheels.util.PaginationUtil;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.context.SecurityContextHolder;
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
    private final CustomerRepository customerRepository;

    public TripServiceImpl(ModelMapperConfig modelMapper,CarRepository carRepository,OwnerRepository ownerRepository,TripRepository tripRepository,CustomerRepository customerRepository) {
        this.modelMapper = modelMapper.modelMapper();
        this.carRepository = carRepository;
        this.ownerRepository = ownerRepository;
        this.customerRepository = customerRepository;
        this.tripRepository = tripRepository;
    }


    @Override
    @Transactional
    public TripResponseDTO createTrip(TripRequestDTO tripRequestDTO, CustomUserDetails customUserDetails) {
        Car car = carRepository.findById(tripRequestDTO.getCarId()).orElseThrow(()->new ResourceNotFoundException(CAR_ENTITY,"id",tripRequestDTO.getCarId()));

        if(!TenantContext.getTenantId().equals(car.getTenantId())) {
            throw new AccessDeniedException("You are not authorized to add trip for this car");
        }

        Trip trip = modelMapper.map(tripRequestDTO,Trip.class);
        trip.setCar(car);
        trip.setTenantId(TenantContext.getTenantId());
        Trip savedTrip = tripRepository.save(trip);
        TripResponseDTO dto = modelMapper.map(savedTrip, TripResponseDTO.class);
        dto.setOwnerName(customUserDetails.getName());
        return dto;
    }

    @Override
    public PaginatedResponseDTO<TripResponseDTO> getTrips(Integer pageNumber, Integer pageSize, String sortBy, TripFilterDTO filters) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by(sortBy));


        Specification<Trip> spec = Specification.allOf(
                TripSpecifications.hasPickupCity(filters.getPickupCity()),
                TripSpecifications.hasDropCity(filters.getDropCity()),
                TripSpecifications.hasTravelDate(filters.getTravelDate()),
                TripSpecifications.hasMinSeats(filters.getMinAvailableSeats()),
                TripSpecifications.priceBetween(filters.getMinPrice(), filters.getMaxPrice())
        );


        Page<Trip> tripPage = tripRepository.findAll(spec, pageable);

        List<TripResponseDTO> tripDTOs = tripPage.getContent()
                .stream()
                .map(trip -> modelMapper.map(trip, TripResponseDTO.class))
                .toList();

        return PaginationUtil.createPaginatedResponse(tripPage,tripDTOs);
    }


    @Override
    public PaginatedResponseDTO<TripResponseDTO> getTripsByOwner(Integer pageNumber, Integer pageSize, String sortBy, UUID tenantId, TripFilterDTO filters) {



        Specification<Trip> spec = Specification.allOf(
                TripSpecifications.byTenantId(tenantId),
                TripSpecifications.hasPickupCity(filters.getPickupCity()),
                TripSpecifications.hasDropCity(filters.getDropCity()),
                TripSpecifications.hasTravelDate(filters.getTravelDate()),
                TripSpecifications.hasMinSeats(filters.getMinAvailableSeats()),
                TripSpecifications.priceBetween(filters.getMinPrice(), filters.getMaxPrice())
        );

        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by(sortBy));

        Page<Trip> trips = tripRepository.findAll(spec, pageable);

        List<TripResponseDTO> tripDTOs = trips.getContent()
                .stream()
                .map(trip -> modelMapper.map(trip, TripResponseDTO.class))
                .toList();

        return PaginationUtil.createPaginatedResponse(trips,tripDTOs);
    }

    @Override
    @Transactional
    public TripResponseDTO updateTrip(UUID tripId, TripUpdateDTO tripUpdateDTO) {
        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new ResourceNotFoundException(TRIP_ENTITY, "id", tripId));


        if (!TenantContext.getTenantId().equals(trip.getTenantId())) {
            throw new AccessDeniedException("You are not authorized to update this trip");
        }

        BeanCopyUtils.copyNonNullAndNonBlankProperties(tripUpdateDTO, trip);
        Trip updatedTrip = tripRepository.save(trip);

        return modelMapper.map(updatedTrip, TripResponseDTO.class);
    }

    @Override
    public void deleteTrip(UUID tripId) {


    }

    @Override
    public PaginatedResponseDTO<TripResponseDTO> getTripsByCar(Integer pageNumber, Integer pageSize, String sortBy, UUID carId,TripFilterDTO filters) {
        carRepository.findById(carId).orElseThrow(()->new ResourceNotFoundException(CAR_ENTITY,"id",carId));

        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by(sortBy));


        Specification<Trip> spec = Specification.allOf(
                TripSpecifications.byCarId(carId),
                TripSpecifications.hasPickupCity(filters.getPickupCity()),
                TripSpecifications.hasDropCity(filters.getDropCity()),
                TripSpecifications.hasTravelDate(filters.getTravelDate()),
                TripSpecifications.hasMinSeats(filters.getMinAvailableSeats()),
                TripSpecifications.priceBetween(filters.getMinPrice(), filters.getMaxPrice())
        );
        Page<Trip> carTrips= tripRepository.findAll(spec, pageable);

        List<TripResponseDTO> tripDTOs = carTrips.getContent()
                .stream()
                .map(t -> modelMapper.map(t, TripResponseDTO.class))
                .toList();

        return PaginationUtil.createPaginatedResponse(carTrips,tripDTOs);

    }

    @Override
    public void deleteAllTrips() {
        tripRepository.deleteAll();
    }
}

