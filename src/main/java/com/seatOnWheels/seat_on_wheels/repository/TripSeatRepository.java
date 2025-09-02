package com.seatOnWheels.seat_on_wheels.repository;

import com.seatOnWheels.seat_on_wheels.entity.TripSeat;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Repository
public interface TripSeatRepository extends JpaRepository<TripSeat, UUID> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select ts from TripSeat ts where ts.trip.id = :tripId and ts.seatCode in :seatCodes")
    List<TripSeat> lockSeats(@Param("tripId") UUID tripId, @Param("seatCodes") Collection<String> seatCodes);
}
