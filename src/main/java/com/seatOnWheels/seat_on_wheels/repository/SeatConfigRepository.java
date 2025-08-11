package com.seatOnWheels.seat_on_wheels.repository;

import com.seatOnWheels.seat_on_wheels.entity.SeatConfig;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;
public interface SeatConfigRepository extends JpaRepository<SeatConfig, UUID> {

    Optional<SeatConfig> findByCarId(UUID carId);

}
