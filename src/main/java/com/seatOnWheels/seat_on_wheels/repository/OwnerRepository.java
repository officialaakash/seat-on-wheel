package com.seatOnWheels.seat_on_wheels.repository;

import com.seatOnWheels.seat_on_wheels.entity.Owner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface OwnerRepository extends JpaRepository<Owner, UUID> {
    Optional<Owner> findByEmail(String email);

    Optional<Owner> findByTenantId(UUID tenantId);
}
