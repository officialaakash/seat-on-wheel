package com.seatOnWheels.seat_on_wheels.service.interfaces;

import com.seatOnWheels.seat_on_wheels.dto.cardtos.CarRequestDTO;
import com.seatOnWheels.seat_on_wheels.dto.cardtos.CarResponseDTO;
import com.seatOnWheels.seat_on_wheels.dto.cardtos.CarUpdateDTO;
import com.seatOnWheels.seat_on_wheels.dto.commondtos.PaginatedResponseDTO;

import java.util.UUID;

/**
 * Service interface for managing cars in the Intercity Travel application.
 * Supports multi-tenancy and role-based access control.
 */
public interface CarService {

    /**
     * Adds a new car for the specified owner.
     * <p>
     * Multi-Tenancy: The car will be associated with the tenant of the given owner.
     * </p>
     *
     * @param carRequestDTO DTO containing car details.
     * @param ownerId       The UUID of the car owner to whom the car belongs.
     * @return The created {@link CarResponseDTO} containing car details.
     *
     * @rolesAllowed {@code CAR_OWNER} (adding for themselves), {@code SUPER_ADMIN} (App Owner, can add for any tenant).
     */
    CarResponseDTO addCar(CarRequestDTO carRequestDTO, UUID ownerId);

    /**
     * Retrieves a paginated list of all cars across all tenants.
     * <p>
     * Multi-Tenancy: Accessible only to the App Owner (SuperAdmin).
     * </p>
     *
     * @param pageNumber The page number (0-based index).
     * @param pageSize   The number of records per page.
     * @param sortBy     The field name to sort results by.
     * @return A paginated list of {@link CarResponseDTO}.
     *
     * @rolesAllowed {@code SUPER_ADMIN} (App Owner only)
     */
    PaginatedResponseDTO<CarResponseDTO> getCars(Integer pageNumber, Integer pageSize, String sortBy);

    /**
     * Retrieves a paginated list of cars belonging to a specific tenant (car owner’s company).
     * <p>
     * Multi-Tenancy: Results are filtered by the provided tenantId.
     * </p>
     *
     * @param pageNumber The page number (0-based index).
     * @param pageSize   The number of records per page.
     * @param sortBy     The field name to sort results by.
     * @param tenantId   The UUID of the tenant whose cars should be listed.
     * @return A paginated list of {@link CarResponseDTO}.
     *
     * @rolesAllowed {@code CAR_OWNER} (view their own cars), {@code SUPER_ADMIN} (App Owner, can view any tenant's cars).
     */
    PaginatedResponseDTO<CarResponseDTO> getCarsByOwner(Integer pageNumber, Integer pageSize, String sortBy, UUID tenantId);

    CarResponseDTO getCarDetails(UUID carId);

    String updateCar(CarUpdateDTO carUpdateDTO, UUID carId);

}
