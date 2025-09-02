package com.seatOnWheels.seat_on_wheels.controller;


import com.seatOnWheels.seat_on_wheels.dto.bookingdtos.GatewayCallbackRequest;
import com.seatOnWheels.seat_on_wheels.service.interfaces.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/gateway/callback")
    public ResponseEntity<Void> callback(@RequestBody GatewayCallbackRequest request) {
        paymentService.handleGatewayCallback(request);
        return ResponseEntity.ok().build();
    }
}

