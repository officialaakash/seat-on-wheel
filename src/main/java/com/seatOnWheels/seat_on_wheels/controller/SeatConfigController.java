package com.seatOnWheels.seat_on_wheels.controller;

import com.seatOnWheels.seat_on_wheels.dto.cardtos.SeatConfigRequestDTO;
import com.seatOnWheels.seat_on_wheels.dto.cardtos.SeatConfigResponseDTO;
import com.seatOnWheels.seat_on_wheels.service.interfaces.SeatConfigService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/seat-config")
@AllArgsConstructor
public class SeatConfigController {

    private SeatConfigService seatConfigService;

    @PostMapping("/{carId}")
    public ResponseEntity<SeatConfigResponseDTO> createOrUpdateSeatConfig(
            @PathVariable UUID carId,
            @Valid  @RequestBody SeatConfigRequestDTO seatConfigRequestDTO
            ){
        return new ResponseEntity<SeatConfigResponseDTO>(seatConfigService.createOrUpdateSeatConfig(seatConfigRequestDTO,carId),HttpStatus.CREATED);
    }


    @GetMapping("/{carId}")
    public ResponseEntity<SeatConfigResponseDTO> getSeatConfig(
            @Valid @PathVariable UUID carId
    ){
        return ResponseEntity.ok(seatConfigService.getSeatConfig(carId));
    }

}
