package com.seatOnWheels.seat_on_wheels.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Exception thrown when a requested resource is not found.
 * This exception results in a 404 Not Found HTTP response.
 */
@Getter
@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException {

    /**
     * -- GETTER --
     *  Get the name of the resource that was not found.
     *
     */
    private final String resourceName;
    /**
     * -- GETTER --
     *  Get the name of the field that caused the exception.
     *
     */
    private final String fieldName;
    /**
     * -- GETTER --
     *  Get the value of the field that caused the exception.
     *
     */
    private final Object fieldValue;

    /**
     * Constructs a new ResourceNotFoundException.
     *
     * @param resourceName The name of the resource (e.g., "Realtor").
     * @param fieldName The name of the field used for lookup (e.g., "id").
     * @param fieldValue The value of the field that caused the exception.
     */
    public ResourceNotFoundException(String resourceName, String fieldName, Object fieldValue) {
        super(String.format("%s not found with %s : '%s'", resourceName, fieldName, fieldValue));
        this.resourceName = resourceName;
        this.fieldName = fieldName;
        this.fieldValue = fieldValue;
    }

}
