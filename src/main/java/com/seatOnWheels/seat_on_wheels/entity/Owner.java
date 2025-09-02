package com.seatOnWheels.seat_on_wheels.entity;

import com.seatOnWheels.seat_on_wheels.common.BaseUser;
import com.seatOnWheels.seat_on_wheels.enums.UserRole;
import com.seatOnWheels.seat_on_wheels.tenant.TenantAware;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

import java.util.UUID;
@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class Owner extends TenantAware {

    @Id
    @GeneratedValue
    @GenericGenerator(name = "uuid2", strategy = "uuid2")
    @Column(columnDefinition = "UUID", updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    private String mobileNumber;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private final UserRole role = UserRole.CAR_OWNER;

}
