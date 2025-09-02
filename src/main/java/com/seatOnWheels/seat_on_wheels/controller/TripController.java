package com.seatOnWheels.seat_on_wheels.controller;

import com.seatOnWheels.seat_on_wheels.dto.tripdtos.TripFilterDTO;
import com.seatOnWheels.seat_on_wheels.dto.tripdtos.TripRequestDTO;
import com.seatOnWheels.seat_on_wheels.dto.commondtos.PaginatedResponseDTO;
import com.seatOnWheels.seat_on_wheels.dto.tripdtos.TripResponseDTO;
import com.seatOnWheels.seat_on_wheels.dto.tripdtos.TripUpdateDTO;
import com.seatOnWheels.seat_on_wheels.security.CustomUserDetails;
import com.seatOnWheels.seat_on_wheels.service.interfaces.TripService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/trip")
@AllArgsConstructor
public class TripController {

    private TripService tripService;

    @PostMapping()
    public ResponseEntity<TripResponseDTO> createTrip(@Valid @RequestBody TripRequestDTO tripRequest,
                                                      @AuthenticationPrincipal CustomUserDetails customUserDetails) {
        return new ResponseEntity<TripResponseDTO>(this.tripService.createTrip(tripRequest, customUserDetails), HttpStatus.CREATED);
    }

    @GetMapping()
    public ResponseEntity<PaginatedResponseDTO<TripResponseDTO>> getTrips(
            @Valid @RequestBody(required = false) TripFilterDTO filters,
            @RequestParam(defaultValue = "0") Integer pageNumber,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(defaultValue = "travelDate") String sortBy
    ) {
        return ResponseEntity.ok(tripService.getTrips(pageNumber, pageSize, sortBy, filters));
    }

    @PutMapping("/update/{tripId}")
    public ResponseEntity<TripResponseDTO> updateTrip(
            @PathVariable UUID tripId,
            @Valid @RequestBody TripUpdateDTO tripUpdateDTO
    ) {
        return new ResponseEntity<TripResponseDTO>(tripService.updateTrip(tripId, tripUpdateDTO), HttpStatus.OK);
    }

    @GetMapping("/car/{carId}")
    public ResponseEntity<PaginatedResponseDTO<TripResponseDTO>> getTripsByCar(
            @PathVariable UUID carId,
            @Valid @ModelAttribute TripFilterDTO filters,
            @RequestParam(defaultValue = "0") Integer pageNumber,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(defaultValue = "travelDate") String sortBy
    ){

        return  ResponseEntity.ok(tripService.getTripsByCar(pageNumber, pageSize, sortBy, carId, filters));

    }


    @GetMapping("/car-owner")
    public ResponseEntity<PaginatedResponseDTO<TripResponseDTO>> getTripByOwner(
            @AuthenticationPrincipal CustomUserDetails customUserDetails,
            @Valid @ModelAttribute TripFilterDTO filters,
            @RequestParam(defaultValue = "0") Integer pageNumber,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(defaultValue = "travelDate") String sortBy
            ){
        UUID tenantId = customUserDetails.getTenantId();
        return ResponseEntity.ok(tripService.getTripsByOwner(pageNumber, pageSize, sortBy, tenantId, filters));
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteTrip() {
        tripService.deleteAllTrips();
        return ResponseEntity.noContent().build();
    }

}
