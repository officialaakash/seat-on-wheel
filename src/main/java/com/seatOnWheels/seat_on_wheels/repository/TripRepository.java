package com.seatOnWheels.seat_on_wheels.repository;

import com.seatOnWheels.seat_on_wheels.entity.Trip;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;
@Repository
public interface TripRepository extends JpaRepository<Trip, UUID> {

    Page<Trip> findAll(Pageable pageable);

    List<Trip> findByCarIdIn(List<UUID> carIds);

    Page<Trip> findByCarIdIn(List<UUID> carIds,Pageable pageable);


}
