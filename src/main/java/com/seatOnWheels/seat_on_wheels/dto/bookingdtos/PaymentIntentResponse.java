package com.seatOnWheels.seat_on_wheels.dto.bookingdtos;


import java.util.UUID;

public record PaymentIntentResponse(
        UUID bookingId,
        String reference,
        String redirectUrl
) {}
