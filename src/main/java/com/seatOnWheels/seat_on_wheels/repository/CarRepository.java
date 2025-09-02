package com.seatOnWheels.seat_on_wheels.repository;

import com.seatOnWheels.seat_on_wheels.entity.Car;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;
@Repository
public interface CarRepository extends JpaRepository<Car, UUID> {

    Page<Car> findAll(Pageable pageable);
    List<Car> findByOwnerId(UUID ownerId);
    Page<Car> findByTenantId(UUID tenantId, Pageable pageable);
    boolean existsByVehicleNumber(String vehicleNumber);

}
