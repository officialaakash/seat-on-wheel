package com.seatOnWheels.seat_on_wheels.controller;

import com.seatOnWheels.seat_on_wheels.dto.bookingdtos.*;
import com.seatOnWheels.seat_on_wheels.dto.commondtos.PaginatedResponseDTO;
import com.seatOnWheels.seat_on_wheels.entity.Booking;
import com.seatOnWheels.seat_on_wheels.security.CustomUserDetails;
import com.seatOnWheels.seat_on_wheels.service.interfaces.BookingService;
import com.seatOnWheels.seat_on_wheels.service.interfaces.PaymentService;
import jakarta.validation.Valid;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

import static com.seatOnWheels.seat_on_wheels.util.Constants.*;

@RestController
@RequestMapping("/api/v1/booking")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;
    private final PaymentService paymentService;

    @PostMapping("/online")
    public ResponseEntity<Booking> createOnline(@RequestBody OnlineBookingRequest req,
                                                @RequestHeader("Idempotency-Key") String key) {
        OnlineBookingRequest enriched = new OnlineBookingRequest(req.tripId(), req.customerId(), req.passengers(), key);
        return ResponseEntity.ok(bookingService.createCustomerBooking(enriched));
    }

    @PostMapping("/offline")
    public ResponseEntity<Booking> createOffline(@RequestBody OfflineBookingRequest req,
                                                 @RequestHeader("Idempotency-Key") String key) {
        OfflineBookingRequest enriched = new OfflineBookingRequest(req.tripId(), req.ownerId(), req.passengers(), req.cashCollectedNow(), key);
        return ResponseEntity.ok(bookingService.createOwnerBooking(enriched));
    }

    @PostMapping("/{id}/cash-collected")
    public ResponseEntity<Booking> cashCollected(@PathVariable UUID id) {
        return ResponseEntity.ok(bookingService.markCashCollected(id));
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<Booking> cancel(@PathVariable UUID id) {
        return ResponseEntity.ok(bookingService.cancelBooking(id));
    }

    @PostMapping("/{id}/payments/gateway/intent")
    public ResponseEntity<PaymentIntentResponse> createIntent(@PathVariable UUID id) {
        return ResponseEntity.ok(paymentService.createGatewayIntent(id));
    }


}
