package com.seatOnWheels.seat_on_wheels.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.seatOnWheels.seat_on_wheels.tenant.TenantAware;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;

@Entity
@Table(name = "trip_posts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EntityListeners(AuditingEntityListener.class)
public class Trip extends TenantAware{

    @Id
    @GeneratedValue
    @GenericGenerator(name = "uuid2", strategy = "uuid2")
    @Column(columnDefinition = "UUID", updatable = false, nullable = false)
    private UUID id;

    private String pickupCity;
    private String dropCity;

    private String pickupLocation;
    private String dropLocation;

    private LocalDate travelDate;

    private LocalTime travelTime;

    private Double pricePerSeat;
    private Integer availableSeats;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "car_id", nullable = false)
    private Car car;

    @CreatedDate
    private LocalDateTime createdAt;

    @CreatedBy
    private String createdBy;

}
