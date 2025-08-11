package com.seatOnWheels.seat_on_wheels.security;

import com.seatOnWheels.seat_on_wheels.repository.CustomerRepository;
import com.seatOnWheels.seat_on_wheels.repository.OwnerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final OwnerRepository ownerRepository;
    private final CustomerRepository customerRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return ownerRepository.findByEmail(email)
                .map(CustomUserDetails::fromOwner)
                .orElseGet(() -> customerRepository.findByEmail(email)
                        .map(CustomUserDetails::fromCustomer)
                        .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email)));
    }
}