package com.seatOnWheels.seat_on_wheels.entity;

import com.seatOnWheels.seat_on_wheels.tenant.TenantAware;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "seat-config")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SeatConfig extends TenantAware {

    @Id
    @GeneratedValue
    @GenericGenerator(name = "uuid2", strategy = "uuid2")
    @Column(columnDefinition = "UUID", updatable = false, nullable = false)
    private UUID id;

    @NotNull
    private int rowCount;

    @NotNull
    private int columnCount;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "seat_positions", joinColumns = @JoinColumn(name = "config_id"))
    private Set<SeatPosition> activeSeats;

    @Embedded
    private SeatPosition driverSeat;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "car_id", nullable = false)
    private Car car;
}
