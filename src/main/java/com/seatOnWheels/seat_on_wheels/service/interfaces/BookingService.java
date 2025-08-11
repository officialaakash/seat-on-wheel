package com.seatOnWheels.seat_on_wheels.service.interfaces;



import com.seatOnWheels.seat_on_wheels.dto.request.BookingRequestDTO;
import com.seatOnWheels.seat_on_wheels.dto.response.BookingResponseDTO;
import com.seatOnWheels.seat_on_wheels.dto.response.PaginatedResponseDTO;

import java.util.UUID;

/**
 * Service interface for managing ride bookings.
 */
public interface BookingService {

    /**
     * Creates a booking for the given ride by a customer.
     *
     * @param requestDTO  the booking request containing ride ID and seat count
     * @param customerId  the ID of the user booking the ride
     * @return the created booking response
     */
    BookingResponseDTO createBooking(BookingRequestDTO requestDTO, UUID customerId);

    /**
     * Returns a list of bookings made by the given customer.
     *
     * @param customerId the customer ID
     * @return list of booking responses
     */
    PaginatedResponseDTO<BookingResponseDTO> getBookingsByCustomer(Integer pageNumber, Integer pageSize, String sortBy,UUID customerId);

    /**
     * Returns all bookings for rides posted by the given car owner.
     *
     * @param ownerId the car owner's ID
     * @return list of bookings across all rides created by the owner
     */
    PaginatedResponseDTO<BookingResponseDTO> getBookingsForOwner(Integer pageNumber, Integer pageSize, String sortBy,UUID ownerId);
}