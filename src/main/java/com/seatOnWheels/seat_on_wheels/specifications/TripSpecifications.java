package com.seatOnWheels.seat_on_wheels.specifications;

import com.seatOnWheels.seat_on_wheels.entity.Trip;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.UUID;

public class TripSpecifications {

    public static Specification<Trip> byCarId(UUID carId) {
        return (root, query, cb) -> cb.equal(root.get("car").get("id"), carId);
    }

    public static Specification<Trip> byTenantId(UUID tenantId) {
        return (root, query, cb) -> cb.equal(root.get("tenantId"), tenantId);
    }

    public static Specification<Trip> hasPickupCity(String pickupCity) {
        return (root, query, cb) ->
                pickupCity == null || pickupCity.isBlank() ? null :
                        cb.equal(cb.lower(root.get("pickupCity")), pickupCity.toLowerCase());
    }

    public static Specification<Trip> hasDropCity(String dropCity) {
        return (root, query, cb) ->
                dropCity == null || dropCity.isBlank() ? null :
                        cb.equal(cb.lower(root.get("dropCity")), dropCity.toLowerCase());
    }

    public static Specification<Trip> hasTravelDate(LocalDate travelDate) {
        return (root, query, cb) ->
                travelDate == null ? null :
                        cb.equal(root.get("travelDate"), travelDate);
    }

    public static Specification<Trip> hasMinSeats(Integer seats) {
        return (root, query, cb) ->
                seats == null ? null :
                        cb.greaterThanOrEqualTo(root.get("availableSeats"), seats);
    }

    public static Specification<Trip> priceBetween(Double min, Double max) {
        return (root, query, cb) -> {
            if (min == null && max == null) return null;
            if (min != null && max != null) {
                return cb.between(root.get("pricePerSeat"), min, max);
            }
            if (min != null) {
                return cb.greaterThanOrEqualTo(root.get("pricePerSeat"), min);
            }
            return cb.lessThanOrEqualTo(root.get("pricePerSeat"), max);
        };
    }
}

