package com.seatOnWheels.seat_on_wheels.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Exception thrown when an asset purpose is invalid for the given file type.
 * This exception results in a 400 Bad Request HTTP response.
 */
@Getter
@ResponseStatus(value = HttpStatus.BAD_REQUEST)
public class InvalidAssetException extends RuntimeException {

    /**
     * -- GETTER --
     *  Get the name of the resource (e.g., "Asset").
     */
    private final String resourceName;

    /**
     * -- GETTER --
     *  Get the name of the field (e.g., "purpose").
     */
    private final String fieldName;

    /**
     * -- GETTER --
     *  Get the value of the field that caused the exception.
     */
    private final Object fieldValue;

    /**
     * Constructs a new InvalidAssetException.
     *
     * @param resourceName The name of the resource (e.g., "Asset").
     * @param fieldName The name of the field used for validation (e.g., "purpose").
     * @param fieldValue The value of the field that caused the exception.
     */
    public InvalidAssetException(String resourceName, String fieldName, Object fieldValue) {
        super(String.format("%s is invalid for %s with value: '%s'", resourceName, fieldName, fieldValue));
        this.resourceName = resourceName;
        this.fieldName = fieldName;
        this.fieldValue = fieldValue;
    }
}
