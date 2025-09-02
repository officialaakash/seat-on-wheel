package com.seatOnWheels.seat_on_wheels.repository;

import com.seatOnWheels.seat_on_wheels.entity.Trip;
import io.micrometer.common.lang.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;
@Repository
public interface TripRepository extends JpaRepository<Trip, UUID> , JpaSpecificationExecutor<Trip> {


    List<Trip> findByCarIdIn(List<UUID> carIds);

    Page<Trip> findByCarIdIn(List<UUID> carIds,Pageable pageable);

    Page<Trip> findByCarId(UUID carId, Pageable pageable, Specification<Trip> spec);

}
