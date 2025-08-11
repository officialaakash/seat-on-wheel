package com.seatOnWheels.seat_on_wheels.util;

public class Constants {

    // ==== Pagination Defaults ====
    public static final String DEFAULT_PAGE_NUMBER = "0";
    public static final String DEFAULT_PAGE_SIZE = "10";
    public static final String DEFAULT_SORT_BY = "id";
    public static final String DEFAULT_SORT_DIR = "asc";

    // ==== Common Messages ====
    public static final String RESOURCE_NOT_FOUND = "Requested resource not found.";
    public static final String INTERNAL_SERVER_ERROR = "An unexpected error occurred. Please try again later.";
    public static final String BAD_REQUEST = "Bad request:";
    public static final String FORBIDDEN = "Access Denied:";
    public static final String USER_NOT_FOUND = "User not found with email:";

    // ==== Entity Names ====
    public static final String CAR_ENTITY = "Car";
    public static final String BOOKING_ENTITY = "Booking";
    public static final String USER_ENTITY = "User";
    public static final String TRIP_ENTITY = "Trip";
    public static final String CUSTOMER_ROLE = "Customer";
    public static final String OWNER_ROLE = "Owner";
    public static final String SEAT_CONFIG = "Seat Config";


    // ==== Permissions ====
    public static final String PERMISSION_CREATE = "CREATE";
    public static final String PERMISSION_READ = "READ";
    public static final String PERMISSION_UPDATE = "UPDATE";
    public static final String PERMISSION_DELETE = "DELETE";

    private Constants() {

    }
}
