package com.seatOnWheels.seat_on_wheels.dto.bookingdtos;

import com.seatOnWheels.seat_on_wheels.entity.SeatPosition;
import com.seatOnWheels.seat_on_wheels.enums.BookingStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/**
 * DTO for returning booking details.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookingResponseDTO {

    private UUID bookingId;

    private UUID tripId;

    private UUID userID;

    private String pickupLocation;
    private String dropLocation;
    private LocalDate travelDate;
    private LocalTime travelTime;

    private String carBrand;
    private String carModel;

    private List<PassengerResponseDTO> passengers;

    private Set<SeatPosition> bookedSeats;
    private Double totalAmount;

    private BookingStatus status;
    private LocalDateTime bookingTime;


}