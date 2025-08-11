package com.seatOnWheels.seat_on_wheels.dto.response;


import com.seatOnWheels.seat_on_wheels.entity.SeatPosition;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SeatConfigResponseDTO {

    private UUID id;

    private UUID carId;

    private Set<SeatPosition> activeSeats;

    private SeatPosition driverSeat;
}
