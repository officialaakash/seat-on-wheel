package com.seatOnWheels.seat_on_wheels.dto.bookingdtos;

import com.seatOnWheels.seat_on_wheels.entity.SeatPosition;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PassengerResponseDTO {

    private String name;

    private Integer age;

    private String gender;

    private SeatPosition seat;

}

