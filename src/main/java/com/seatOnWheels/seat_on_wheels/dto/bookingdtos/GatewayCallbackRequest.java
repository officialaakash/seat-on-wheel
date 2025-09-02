package com.seatOnWheels.seat_on_wheels.dto.bookingdtos;


public record GatewayCallbackRequest(
        String reference,
        String status,
        String gatewayTxnId,
        String signature
) {}
