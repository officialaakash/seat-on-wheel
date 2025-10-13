package com.seatOnWheels.seat_on_wheels.dto.bookingdtos;



import java.util.List;
import java.util.UUID;

public record OnlineBookingRequest(

        UUID tripId,
        UUID customerId,
        List<PassengerRequest> passengers,
        String idempotencyKey
) {}
