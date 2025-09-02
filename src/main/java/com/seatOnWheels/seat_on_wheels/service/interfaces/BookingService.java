package com.seatOnWheels.seat_on_wheels.service.interfaces;


import com.seatOnWheels.seat_on_wheels.dto.bookingdtos.OfflineBookingRequest;
import com.seatOnWheels.seat_on_wheels.dto.bookingdtos.OnlineBookingRequest;


import com.seatOnWheels.seat_on_wheels.entity.Booking;

import java.util.UUID;

/**
 * Service interface for handling seat bookings in the SeatOnWheels system.
 * <p>
 * Provides methods for:
 * <ul>
 *     <li>Customer online booking creation (via payment gateway)</li>
 *     <li>Owner offline booking creation (cash now or later)</li>
 *     <li>Marking a cash booking as paid</li>
 *     <li>Cancelling bookings and releasing seats</li>
 * </ul>
 *
 * All booking methods should enforce seat availability checks and
 * database-level locks to prevent double booking.
 *
 * @author
 */
public interface BookingService {

    /**
     * Creates a new booking for a customer for an online payment flow.
     *
     * @param request the online booking request containing trip, customer, passengers, and idempotency key
     * @return the persisted {@link Booking} entity
     * @throws IllegalStateException if seats are not available or duplicate idempotency key used
     */
    Booking createCustomerBooking(OnlineBookingRequest request);

    /**
     * Creates a new booking for an owner for an offline payment flow.
     *
     * @param request the offline booking request containing trip, owner, passengers, payment preference, and idempotency key
     * @return the persisted {@link Booking} entity
     * @throws IllegalStateException if seats are not available or duplicate idempotency key used
     */
    Booking createOwnerBooking(OfflineBookingRequest request);

    /**
     * Marks a pending offline cash booking as paid and confirms it.
     *
     * @param bookingId the unique booking identifier
     * @return the updated {@link Booking} with status {@code CONFIRMED}
     * @throws IllegalStateException if not a cash booking or already paid/cancelled
     */
    Booking markCashCollected(UUID bookingId);

    /**
     * Cancels an existing booking and releases the reserved seats.
     *
     * @param bookingId the unique booking identifier
     * @return the updated {@link Booking} with status {@code CANCELLED}
     * @throws IllegalStateException if booking not found
     */
    Booking cancelBooking(UUID bookingId);
}
