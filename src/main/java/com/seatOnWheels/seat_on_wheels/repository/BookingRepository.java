package com.seatOnWheels.seat_on_wheels.repository;

import com.seatOnWheels.seat_on_wheels.entity.Booking;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
@Repository
public interface BookingRepository extends JpaRepository<Booking, UUID> {

    Page<Booking> findByCustomerId(UUID customerId,Pageable pageable);

    Page<Booking> findByTripIdIn(List<UUID> tripIds, Pageable pageable);

    Optional<Booking> findByIdempotencyKey(String key);

}
