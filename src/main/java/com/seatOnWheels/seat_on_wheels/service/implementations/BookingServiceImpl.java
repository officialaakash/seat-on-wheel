package com.seatOnWheels.seat_on_wheels.service.implementations;

import com.seatOnWheels.seat_on_wheels.config.ModelMapperConfig;
import com.seatOnWheels.seat_on_wheels.dto.request.BookingRequestDTO;
import com.seatOnWheels.seat_on_wheels.dto.request.PassengerRequestDTO;
import com.seatOnWheels.seat_on_wheels.dto.response.BookingResponseDTO;
import com.seatOnWheels.seat_on_wheels.dto.response.PaginatedResponseDTO;
import com.seatOnWheels.seat_on_wheels.entity.*;
import com.seatOnWheels.seat_on_wheels.enums.BookingStatus;
import com.seatOnWheels.seat_on_wheels.exception.BadRequestException;
import com.seatOnWheels.seat_on_wheels.exception.ResourceNotFoundException;
import com.seatOnWheels.seat_on_wheels.repository.*;
import com.seatOnWheels.seat_on_wheels.service.interfaces.BookingService;
import com.seatOnWheels.seat_on_wheels.util.PaginationUtil;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Role;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import static com.seatOnWheels.seat_on_wheels.enums.UserRole.CAR_OWNER;
import static com.seatOnWheels.seat_on_wheels.enums.UserRole.CUSTOMER;
import static com.seatOnWheels.seat_on_wheels.util.Constants.*;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final  CustomerRepository customerRepository;
    private final CarRepository carRepository;
    private final TripRepository tripRepository;
    private final ModelMapper modelMapper;
    private final SeatConfigRepository seatConfigRepository;

    public BookingServiceImpl(BookingRepository bookingRepository, CustomerRepository
            customerRepository, CarRepository carRepository, TripRepository tripRepository, ModelMapperConfig modelMapper,SeatConfigRepository seatConfigRepository) {
        this.bookingRepository = bookingRepository;
        this.customerRepository = customerRepository;
        this.carRepository = carRepository;
        this.tripRepository = tripRepository;
        this.modelMapper = modelMapper.modelMapper();
        this.seatConfigRepository = seatConfigRepository;
    }

    @Override
    @Transactional
    public BookingResponseDTO createBooking(BookingRequestDTO requestDTO, UUID customerId) {

        Trip trip = tripRepository.findById(requestDTO.getTripId())
                .orElseThrow(() -> new ResourceNotFoundException(TRIP_ENTITY, "id", requestDTO.getTripId()));

        Customer customer =  customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException(CUSTOMER_ROLE, "id", customerId));

        List<SeatPosition> requestedSeats = requestDTO.getPassengers().stream()
                .map(PassengerRequestDTO::getSeat)
                .toList();

        if (requestedSeats.isEmpty()) {
            throw new BadRequestException("At least one seat must be selected");
        }

        Set<SeatPosition> uniqueSeats = new HashSet<>(requestedSeats);
        if (uniqueSeats.size() != requestedSeats.size()) {
            throw new BadRequestException("Duplicate seat selections are not allowed");
        }

        SeatConfig seatConfig = seatConfigRepository.findByCarId(trip.getCar().getId())
                .orElseThrow(() -> new ResourceNotFoundException("SeatConfig", "carId", trip.getCar().getId()));

        for (SeatPosition seat : requestedSeats) {
            boolean isValidSeat = seatConfig.getActiveSeats().stream()
                    .anyMatch(active -> active.equals(seat) && Boolean.TRUE.equals(active.isAvailable()));

            if (!isValidSeat) {
                throw new BadRequestException("Seat " + seat.getSeatCode() + " is already booked");
            }
        }

        if (trip.getAvailableSeats() < requestedSeats.size()) {
            throw new BadRequestException("Not enough seats available");
        }


        double totalAmount = requestedSeats.size() * trip.getPricePerSeat();

        Set<String> seatCodes = requestedSeats.stream()
                .map(SeatPosition::getSeatCode)
                .collect(Collectors.toSet());

        Booking booking = Booking.builder()
                .bookingTime(LocalDateTime.now())
                .bookedSeats(new HashSet<>(seatCodes))
                .customer(customer)
                .trip(trip)
                .totalAmount(totalAmount)
                .status(BookingStatus.CONFIRMED)
                .build();

        List<Passenger> passengers = requestDTO.getPassengers().stream()
                .map(p -> {
                    Passenger passenger = modelMapper.map(p, Passenger.class);
                    passenger.setBooking(booking);
                    return passenger;
                })
                .toList();

        booking.setPassengers(passengers);

        requestedSeats.forEach(seat -> seat.setAvailable(false));
        trip.setAvailableSeats(trip.getAvailableSeats() - requestedSeats.size());

        seatConfigRepository.save(seatConfig);
        tripRepository.save(trip);
        Booking savedBooking = bookingRepository.save(booking);

        return modelMapper.map(savedBooking, BookingResponseDTO.class);
    }


    @Override
    public PaginatedResponseDTO<BookingResponseDTO> getBookingsByCustomer(Integer pageNumber, Integer pageSize, String sortBy,UUID customerId) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by(sortBy));
        Customer customer = customerRepository.findById(customerId).orElseThrow(()->
                new ResourceNotFoundException(CUSTOMER_ROLE,"id",customerId));

        Page<Booking> bookingPage = bookingRepository.findByCustomerId(customer.getId(),pageable);

        List<BookingResponseDTO>  data = bookingPage.getContent().stream().map(booking -> modelMapper.map(booking, BookingResponseDTO.class)).toList();

        return PaginationUtil.createPaginatedResponse(bookingPage,data);
    }

    @Override
    public PaginatedResponseDTO<BookingResponseDTO> getBookingsForOwner(
            Integer pageNumber,
            Integer pageSize,
            String sortBy,
            UUID ownerId) {

        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by(sortBy));

         customerRepository.findById(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException(OWNER_ROLE, "id", ownerId));

        List<UUID> carIds = carRepository.findByOwnerId(ownerId).stream()
                .map(Car::getId)
                .toList();

        List<UUID> tripIds = tripRepository.findByCarIdIn(carIds).stream()
                .map(Trip::getId)
                .toList();



        Page<Booking> bookingPage = bookingRepository.findByTripIdIn(tripIds, pageable);

        List<BookingResponseDTO> data = bookingPage.getContent().stream()
                .map(booking -> modelMapper.map(booking, BookingResponseDTO.class))
                .toList();

        return PaginationUtil.createPaginatedResponse(bookingPage, data);
    }

}
