package com.seatOnWheels.seat_on_wheels.dto.bookingdtos;


public record PassengerRequest(
        String name,
        Integer age,
        String gender,
        String seatCode
) {}
