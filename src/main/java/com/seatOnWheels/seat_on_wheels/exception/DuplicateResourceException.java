package com.seatOnWheels.seat_on_wheels.exception;

public class DuplicateResourceException extends RuntimeException {

    /**
     * Constructs a new ResourceNotFoundException.
     *
     * @param resourceName The name of the resource (e.g., "Realtor").
     */

    public DuplicateResourceException(String resourceName) {
        super(String.format("Car with name " + resourceName + "' already exists."));
    }
}
