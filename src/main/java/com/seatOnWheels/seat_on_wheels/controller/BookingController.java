package com.seatOnWheels.seat_on_wheels.controller;

import com.seatOnWheels.seat_on_wheels.dto.request.BookingRequestDTO;
import com.seatOnWheels.seat_on_wheels.dto.response.BookingResponseDTO;
import com.seatOnWheels.seat_on_wheels.dto.response.PaginatedResponseDTO;
import com.seatOnWheels.seat_on_wheels.security.CustomUserDetails;
import com.seatOnWheels.seat_on_wheels.service.interfaces.BookingService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

import static com.seatOnWheels.seat_on_wheels.util.Constants.*;

@RestController
@RequestMapping("/api/v1/booking")
@NoArgsConstructor
public class BookingController {

    @Autowired
    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    private BookingService bookingService;

    @PostMapping
    public ResponseEntity<BookingResponseDTO> createBooking(@Valid @RequestBody BookingRequestDTO bookingRequestDTO,
    @AuthenticationPrincipal CustomUserDetails userDetails){
        UUID customerId = userDetails.getId();
        return new ResponseEntity<BookingResponseDTO>(bookingService.createBooking(bookingRequestDTO,customerId),HttpStatus.CREATED);
    }

    @GetMapping("/customer")
    public ResponseEntity<PaginatedResponseDTO<BookingResponseDTO>> getBookingByCustomer(
            @RequestParam(defaultValue = DEFAULT_PAGE_NUMBER ) Integer pageNumber,
            @RequestParam(defaultValue = DEFAULT_PAGE_SIZE) Integer pageSize,
            @RequestParam(defaultValue = DEFAULT_SORT_BY) String sortBy,
            @AuthenticationPrincipal CustomUserDetails userDetails){
        UUID customerId = userDetails.getId();
        return  ResponseEntity.ok(bookingService.getBookingsByCustomer(pageNumber,pageSize,sortBy,customerId));
    }

    @GetMapping("/owner")
    private ResponseEntity<PaginatedResponseDTO<BookingResponseDTO>> getBookingForOwner(
            @RequestParam(defaultValue = DEFAULT_PAGE_NUMBER ) Integer pageNumber,
            @RequestParam(defaultValue = DEFAULT_PAGE_SIZE) Integer pageSize,
            @RequestParam(defaultValue = DEFAULT_SORT_BY) String sortBy,
            @AuthenticationPrincipal CustomUserDetails userDetails) {

        UUID ownerId = userDetails.getId();
        return ResponseEntity.ok(bookingService.getBookingsForOwner(pageNumber,pageSize,sortBy,ownerId));
    }

}
