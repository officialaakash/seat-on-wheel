package com.seatOnWheels.seat_on_wheels.repository;

import com.seatOnWheels.seat_on_wheels.entity.SeatConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
@Repository
public interface SeatConfigRepository extends JpaRepository<SeatConfig, UUID> {

    Optional<SeatConfig> findByCarId(UUID carId);

}
