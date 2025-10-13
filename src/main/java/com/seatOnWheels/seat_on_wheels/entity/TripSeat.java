package com.seatOnWheels.seat_on_wheels.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "trip_seats", uniqueConstraints = {
        @UniqueConstraint(name = "trip_seat_code", columnNames = {"trip_id", "seatCode"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TripSeat {

    @Id
    @GeneratedValue
    @Column(columnDefinition = "UUID")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trip_id", nullable = false)
    private Trip trip;

    @Column(nullable = false, length = 10)
    private String seatCode;

    @Column(nullable = false)
    private boolean available = true;

    @Version
    private UUID version;
}

