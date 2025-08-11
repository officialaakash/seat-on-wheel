package com.seatOnWheels.seat_on_wheels.controller;

import com.seatOnWheels.seat_on_wheels.dto.request.TripRequestDTO;
import com.seatOnWheels.seat_on_wheels.dto.response.PaginatedResponseDTO;
import com.seatOnWheels.seat_on_wheels.dto.response.TripResponseDTO;
import com.seatOnWheels.seat_on_wheels.security.CustomUserDetails;
import com.seatOnWheels.seat_on_wheels.service.interfaces.TripService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import static com.seatOnWheels.seat_on_wheels.util.Constants.*;

@RestController
@RequestMapping("/api/v1/trip")
@AllArgsConstructor
public class TripController {

    private TripService tripService;

    @PostMapping
    public ResponseEntity<TripResponseDTO> createTrip(@Valid @RequestBody TripRequestDTO tripRequest,
                                                      @AuthenticationPrincipal CustomUserDetails customUserDetails){
        return new ResponseEntity<TripResponseDTO>(this.tripService.createTrip(tripRequest,customUserDetails), HttpStatus.CREATED);
    }

    @GetMapping
    ResponseEntity<PaginatedResponseDTO<TripResponseDTO>> getTrip(
            @RequestParam(defaultValue = DEFAULT_PAGE_NUMBER ) Integer pageNumber,
            @RequestParam(defaultValue = DEFAULT_PAGE_SIZE) Integer pageSize,
            @RequestParam(defaultValue = DEFAULT_SORT_BY) String sortBy
    ){
        return ResponseEntity.ok(tripService.getTrips(pageNumber,pageSize,sortBy));
    }

}
