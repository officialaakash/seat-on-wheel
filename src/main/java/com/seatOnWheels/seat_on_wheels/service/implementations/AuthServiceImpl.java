package com.seatOnWheels.seat_on_wheels.service.implementations;

import com.seatOnWheels.seat_on_wheels.dto.response.AuthResponseDTO;
import com.seatOnWheels.seat_on_wheels.dto.request.UserLoginRequestDTO;
import com.seatOnWheels.seat_on_wheels.dto.request.UserSignupRequestDTO;
import com.seatOnWheels.seat_on_wheels.entity.Customer;
import com.seatOnWheels.seat_on_wheels.entity.Owner;
import com.seatOnWheels.seat_on_wheels.enums.UserRole;
import com.seatOnWheels.seat_on_wheels.repository.CustomerRepository;
import com.seatOnWheels.seat_on_wheels.repository.OwnerRepository;
import com.seatOnWheels.seat_on_wheels.security.CustomUserDetails;
import com.seatOnWheels.seat_on_wheels.security.JwtTokenProvider;
import com.seatOnWheels.seat_on_wheels.service.interfaces.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final OwnerRepository ownerRepository;
    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    @Override
    public String register(UserSignupRequestDTO dto, UserRole role) {
        switch (role) {
            case CAR_OWNER:
                registerOwner(dto);
                return "Owner registered successfully";
            case CUSTOMER:
                registerCustomer(dto);
                return "Customer registered successfully";
            default:
                throw new IllegalArgumentException("Unsupported role: " + role);
        }

    }

    @Override
    public AuthResponseDTO login(UserLoginRequestDTO dto, UserRole role) {
        return switch (role) {
            case CAR_OWNER -> authenticateOwner(dto);
            case CUSTOMER -> authenticateCustomer(dto);
            default -> throw new IllegalArgumentException("Unsupported user role: " + role);
        };
    }



    private void registerOwner(UserSignupRequestDTO dto) {
        if (ownerRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already in use");
        }

        UUID id = UUID.randomUUID();
        Owner owner = Owner.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .id(id)
                .mobileNumber(dto.getMobNo())
                .password(passwordEncoder.encode(dto.getPassword()))
                .build();
        owner.setTenantId(id);
        ownerRepository.save(owner);
    }

    private void registerCustomer(UserSignupRequestDTO dto) {
        if (customerRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already in use");
        }

        Customer customer = Customer.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .mobileNumber(dto.getMobNo())
                .password(passwordEncoder.encode(dto.getPassword()))
                .build();

        customerRepository.save(customer);
    }


    private AuthResponseDTO authenticateOwner(UserLoginRequestDTO dto) {
        Owner owner = ownerRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new UsernameNotFoundException("Invalid email or password"));

        validatePassword(dto.getPassword(), owner.getPassword());

        CustomUserDetails userDetails = CustomUserDetails.fromOwner(owner);
        String token = jwtTokenProvider.generateToken(userDetails);
        System.out.println("DV" + owner.getTenantId());
        return AuthResponseDTO.builder()
                .userId(owner.getId())
                .name(owner.getName())
                .role(owner.getRole())
                .tenantId(owner.getTenantId())
                .token(token)
                .build();
    }

    private AuthResponseDTO authenticateCustomer(UserLoginRequestDTO dto) {
        Customer customer = customerRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new UsernameNotFoundException("Invalid email or password"));

        validatePassword(dto.getPassword(), customer.getPassword());

        CustomUserDetails userDetails = CustomUserDetails.fromCustomer(customer);
        String token = jwtTokenProvider.generateToken(userDetails);
        return AuthResponseDTO.builder()
                .userId(customer.getId())
                .name(customer.getName())
                .token(token)
                .build();
    }

    private void validatePassword(String rawPassword, String encodedPassword) {
        if (!passwordEncoder.matches(rawPassword, encodedPassword)) {
            throw new BadCredentialsException("Invalid email or password");
        }
    }
}

