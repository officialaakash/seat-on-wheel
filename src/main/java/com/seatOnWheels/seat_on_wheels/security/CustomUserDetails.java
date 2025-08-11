package com.seatOnWheels.seat_on_wheels.security;

import com.seatOnWheels.seat_on_wheels.entity.Customer;
import com.seatOnWheels.seat_on_wheels.entity.Owner;
import com.seatOnWheels.seat_on_wheels.enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Getter
@AllArgsConstructor
public class CustomUserDetails implements UserDetails {

    private UUID id;
    private String email;
    private String password;
    private UserRole role;
    private String name;
    private UUID tenantId;

    public static CustomUserDetails fromOwner(Owner owner) {
        return new CustomUserDetails(owner.getId(), owner.getEmail(), owner.getPassword(), owner.getRole(),owner.getName(),owner.getTenantId());
    }

    public static CustomUserDetails fromCustomer(Customer customer) {
        return new CustomUserDetails(
                customer.getId(),
                customer.getEmail(),
                customer.getPassword(),
                customer.getRole(),
                customer.getName(),null
        );
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(() -> "ROLE_" + role.name());
    }

    @Override public String getUsername() { return email; }
    @Override public boolean isAccountNonExpired() { return true; }
    @Override public boolean isAccountNonLocked() { return true; }
    @Override public boolean isCredentialsNonExpired() { return true; }
    @Override public boolean isEnabled() { return true; }
}