package com.seatOnWheels.seat_on_wheels.dto.bookingdtos;


import java.util.List;
import java.util.UUID;

public record OfflineBookingRequest(
        UUID tripId,
        UUID ownerId,
        List<PassengerRequest> passengers,
        boolean cashCollectedNow,
        String idempotencyKey
) {}
