package com.seatOnWheels.seat_on_wheels.controller;

import com.seatOnWheels.seat_on_wheels.dto.request.CarRequestDTO;
import com.seatOnWheels.seat_on_wheels.dto.response.CarResponseDTO;
import com.seatOnWheels.seat_on_wheels.dto.response.PaginatedResponseDTO;
import com.seatOnWheels.seat_on_wheels.security.CustomUserDetails;
import com.seatOnWheels.seat_on_wheels.service.interfaces.CarService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

import static com.seatOnWheels.seat_on_wheels.util.Constants.*;

@RestController
@RequestMapping("/api/v1/car")
public class CarController {

    private CarService carService;

    @Autowired
    public CarController(CarService carService) {
        this.carService = carService;
    }

    @PostMapping()
    public ResponseEntity<CarResponseDTO> addCar(@Valid @RequestBody CarRequestDTO carRequestDTO,
                                                 @AuthenticationPrincipal CustomUserDetails userDetails){
        UUID ownerId = userDetails.getId();
        return new ResponseEntity<CarResponseDTO>(carService.addCar(carRequestDTO,ownerId),HttpStatus.CREATED);
    }

    @GetMapping()
    public ResponseEntity<PaginatedResponseDTO<CarResponseDTO>> getCar(
            @RequestParam(defaultValue = DEFAULT_PAGE_NUMBER ) Integer pageNumber,
            @RequestParam(defaultValue = DEFAULT_PAGE_SIZE) Integer pageSize,
            @RequestParam(defaultValue = DEFAULT_SORT_BY) String sortBy
    ){
        return ResponseEntity.ok(carService.getCars(pageNumber,pageSize,sortBy));
    }

    @GetMapping("/owner")
    public ResponseEntity<PaginatedResponseDTO<CarResponseDTO>> getCarsByOwner(
            @RequestParam(defaultValue = DEFAULT_PAGE_NUMBER ) Integer pageNumber,
            @RequestParam(defaultValue = DEFAULT_PAGE_SIZE) Integer pageSize,
            @RequestParam(defaultValue = DEFAULT_SORT_BY) String sortBy,
            @AuthenticationPrincipal CustomUserDetails userDetails)
    {
    UUID ownerID = userDetails.getId();
    return ResponseEntity.ok(carService.getCarsByOwner(pageNumber,pageSize,sortBy,ownerID));

    }
}
