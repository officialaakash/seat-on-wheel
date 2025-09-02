package com.seatOnWheels.seat_on_wheels.service.interfaces;

import com.seatOnWheels.seat_on_wheels.dto.tripdtos.TripFilterDTO;
import com.seatOnWheels.seat_on_wheels.dto.commondtos.PaginatedResponseDTO;
import com.seatOnWheels.seat_on_wheels.dto.tripdtos.TripRequestDTO;
import com.seatOnWheels.seat_on_wheels.dto.tripdtos.TripResponseDTO;
import com.seatOnWheels.seat_on_wheels.dto.tripdtos.TripUpdateDTO;
import com.seatOnWheels.seat_on_wheels.security.CustomUserDetails;

import java.util.UUID;
/**
 * Service interface for managing trips.
 * <p>
 * Supports multi-tenancy and role-based access control:
 * <ul>
 *     <li>{@code SUPER_ADMIN} → App Owner, can manage and view trips across all tenants.</li>
 *     <li>{@code CAR_OWNER} → Can manage trips for rides they own.</li>
 *     <li>{@code CUSTOMER} → Can view trips they have booked or are eligible to book.</li>
 * </ul>
 * </p>
 */
public interface TripService {

    /**
     * Creates a new trip.
     * <p>
     * Multi-Tenancy: The trip will be associated with the tenant of the authenticated user.
     * </p>
     *
     * @param tripRequestDTO    The DTO containing trip details.
     * @param customUserDetails Authenticated user details containing tenant and role info.
     * @return The created {@link TripResponseDTO}.
     *
     * @rolesAllowed {@code CAR_OWNER} (create trips for their own cars),
     *               {@code SUPER_ADMIN} (App Owner, can create for any tenant).
     */
    TripResponseDTO createTrip(TripRequestDTO   tripRequestDTO, CustomUserDetails customUserDetails);

    /**
     * Retrieves a paginated and optionally filtered list of trips.
     * <p>
     * <strong>Multi-Tenancy Access Rules:</strong>
     * <ul>
     *     <li>{@code SUPER_ADMIN} — Can view trips across all tenants.</li>
     *     <li>{@code CUSTOMER} — Can view only trips available within their own tenant.</li>
     *     <li>{@code CAR_OWNER} — No direct access; should use car-specific trip retrieval methods.</li>
     * </ul>
     * </p>
     *
     * <p>
     * <strong>Filtering:</strong> Supports optional filters for pickup city, drop city,
     * travel date, minimum available seats, and price range.
     * Null filter values are ignored.
     * </p>
     *
     * @param pageNumber The page number (0-based index).
     * @param pageSize   The number of records per page.
     * @param sortBy     The field name to sort results by.
     * @param filters    An instance of {@link TripFilterDTO} containing filter criteria.
     * @return A {@link PaginatedResponseDTO} containing a list of {@link TripResponseDTO} and pagination metadata.
     *
     * @rolesAllowed {@code SUPER_ADMIN}, {@code CUSTOMER}
     * @since 1.0
     */
    PaginatedResponseDTO<TripResponseDTO> getTrips(Integer pageNumber, Integer pageSize, String sortBy, TripFilterDTO filters);


    /**
     * Retrieves a paginated list of trips created by a specific car owner.
     *
     * @param pageNumber The page number (0-based index).
     * @param pageSize   The number of records per page.
     * @param sortBy     The field name to sort results by.
     * @param tenantId    The UUID of the tenant.
     * @return A paginated list of {@link TripResponseDTO}.
     *
     * @rolesAllowed {@code CAR_OWNER} (view own trips),
     *               {@code SUPER_ADMIN} (view trips for any tenant).
     */
    PaginatedResponseDTO<TripResponseDTO> getTripsByOwner(Integer pageNumber, Integer pageSize, String sortBy, UUID tenantId, TripFilterDTO filters);

    /**
     * Updates an existing trip.
     *
     * @param tripId            The UUID of the trip to update.
     * @param tripUpdateDTO    The DTO containing updated trip details.
     * @return The updated {@link TripResponseDTO}.
     *
     * @rolesAllowed {@code CAR_OWNER} (update their own trips),
     *               {@code SUPER_ADMIN} (update any tenant's trips).
     */
    TripResponseDTO updateTrip(UUID tripId, TripUpdateDTO tripUpdateDTO);

    /**
     * Deletes a trip.
     *
     * @param tripId            The UUID of the trip to delete.
     *
     * @rolesAllowed {@code CAR_OWNER} (delete their own trips),
     *               {@code SUPER_ADMIN} (delete any tenant's trips).
     */
    void deleteTrip(UUID tripId);


    /**
     * Retrieves a paginated list of trips for a specific car.
     * <p>
     * Multi-Tenancy: Results are filtered by the car's tenant association.
     * </p>
     *
     * @param pageNumber The page number (0-based index).
     * @param pageSize   The number of records per page.
     * @param sortBy     The field name to sort results by.
     * @param carId      The UUID of the car whose trips are to be retrieved.
     * @return A paginated list of {@link TripResponseDTO}.
     *
     * @rolesAllowed {@code CAR_OWNER} (view trips for their own car),
     *               {@code CUSTOMER} (view trips for booking purposes),
     *               {@code SUPER_ADMIN} (view trips for any car in any tenant).
     */
    PaginatedResponseDTO<TripResponseDTO> getTripsByCar(Integer pageNumber, Integer pageSize, String sortBy, UUID carId,TripFilterDTO filters);

     void deleteAllTrips();

}
