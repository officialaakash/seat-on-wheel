package com.seatOnWheels.seat_on_wheels.security;

import com.seatOnWheels.seat_on_wheels.enums.UserRole;
import com.seatOnWheels.seat_on_wheels.tenant.TenantContext;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {


    private final JwtTokenProvider tokenProvider;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain chain) throws ServletException, IOException {

        try {
            String token = getJwtFromRequest(request);

            if (token != null && tokenProvider.validateToken(token)) {
                Claims claims = tokenProvider.getClaims(token);

                String email = claims.getSubject();
                String userId = claims.get("userId", String.class);
                String role = claims.get("role", String.class);
                String name = claims.get("name", String.class);
                String tenantId = claims.get("tenantId", String.class);

                CustomUserDetails userDetails = new CustomUserDetails(
                        UUID.fromString(userId),
                        email,
                        null,
                        UserRole.valueOf(role),
                        name,
                        tenantId != null ? UUID.fromString(tenantId) : null
                );

                if (userDetails.getRole() == UserRole.CAR_OWNER) {
                    {
                        TenantContext.setTenantId(userDetails.getTenantId());
                    }
                }
                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }

            chain.doFilter(request, response);
        } finally {
            TenantContext.clear();
        }
    }


    private String getJwtFromRequest(HttpServletRequest request) {
        String bearer = request.getHeader("Authorization");
        if (bearer != null && bearer.startsWith("Bearer ")) {
            return bearer.substring(7);
        }
        return null;
    }

}
