package com.seatOnWheels.seat_on_wheels.service.implementations;



import com.seatOnWheels.seat_on_wheels.dto.bookingdtos.GatewayCallbackRequest;
import com.seatOnWheels.seat_on_wheels.dto.bookingdtos.PaymentIntentResponse;
import com.seatOnWheels.seat_on_wheels.entity.*;
import com.seatOnWheels.seat_on_wheels.enums.*;
import com.seatOnWheels.seat_on_wheels.repository.*;
import com.seatOnWheels.seat_on_wheels.service.interfaces.PaymentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final BookingRepository bookingRepo;
    private final PaymentRepository paymentRepo;

    @Transactional
    public PaymentIntentResponse createGatewayIntent(UUID bookingId) {
        Booking booking = bookingRepo.findById(bookingId).orElseThrow(() -> new NoSuchElementException("Booking not found"));
        if (booking.getPaymentMode() != PaymentMode.GATEWAY) throw new IllegalStateException("Not a gateway booking");
        if (booking.getStatus() == BookingStatus.CANCELLED) throw new IllegalStateException("Booking cancelled");

        Payment payment = paymentRepo.findByBookingId(booking.getId()).stream()
                .filter(p -> p.getMode() == PaymentMode.GATEWAY)
                .findFirst().orElseThrow(() -> new IllegalStateException("Payment row missing"));

        if (payment.getReference() != null) {
            return new PaymentIntentResponse(booking.getId(), payment.getReference(),
                    "https://gateway.example/pay/" + payment.getReference());
        }

        // In a real integration, call Stripe/PayU/etc. to create an intent and store its id as reference[14][16]
        String reference = "PAY-" + UUID.randomUUID();
        payment.setReference(reference);
        paymentRepo.save(payment);

        // Redirect URL is gateway-specific; fill from provider response
        return new PaymentIntentResponse(booking.getId(), reference, "https://gateway.example/pay/" + reference);
    }

    @Transactional
    public void handleGatewayCallback(GatewayCallbackRequest cb) {
        // Verify webhook signature using raw body + header with provider library (Stripe docs)[1][2][5][11]
        // Example steps: get raw body, read "Stripe-Signature" header, call Webhook.constructEvent(rawBody, sig, endpointSecret)
        // Raw-body capture examples exist for Spring[3][5][8]

        Payment payment = paymentRepo.findByReference(cb.reference())
                .orElseThrow(() -> new NoSuchElementException("Unknown payment reference"));

        // Idempotent: ignore duplicate success notifications[10][16][7]
        if (payment.getStatus() == PaymentStatus.PAID) return;

        Booking booking = payment.getBooking();

        if ("SUCCESS".equalsIgnoreCase(cb.status())) {
            payment.setStatus(PaymentStatus.PAID);
            payment.setGatewayTxnId(cb.gatewayTxnId());
            paymentRepo.save(payment);

            booking.setPaymentStatus(PaymentStatus.PAID);
            booking.setStatus(BookingStatus.CONFIRMED);
            bookingRepo.save(booking);

        } else if ("FAILED".equalsIgnoreCase(cb.status())) {
            payment.setStatus(PaymentStatus.FAILED);
            paymentRepo.save(payment);
            // Optionally, schedule cancellation if not retried in N minutes
        } else {
            // Unknown/no-op; log and return
        }
    }
}
