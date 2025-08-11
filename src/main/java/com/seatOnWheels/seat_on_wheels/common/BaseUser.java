package com.seatOnWheels.seat_on_wheels.common;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Builder;
import lombok.Data;

@MappedSuperclass
@Data
public abstract class BaseUser {

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    private String mobileNumber;

}
