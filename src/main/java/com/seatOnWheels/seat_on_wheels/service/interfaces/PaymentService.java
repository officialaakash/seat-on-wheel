package com.seatOnWheels.seat_on_wheels.service.interfaces;


import com.seatOnWheels.seat_on_wheels.dto.bookingdtos.GatewayCallbackRequest;
import com.seatOnWheels.seat_on_wheels.dto.bookingdtos.PaymentIntentResponse;

import java.util.UUID;

/**
 * Service interface for processing payments in the SeatOnWheels system.
 * <p>
 * Handles:
 * <ul>
 *     <li>Creating payment intents for online gateway transactions</li>
 *     <li>Processing asynchronous gateway callbacks (webhooks)</li>
 * </ul>
 *
 * Implementation should ensure idempotency and secure webhook verification.
 *
 * Example providers: Stripe, PayU, Razorpay, etc.
 *
 */
public interface PaymentService {

    /**
     * Creates a payment intent for a booking using a payment gateway.
     * <p>
     * If an intent already exists for the booking, returns the existing one (idempotent).
     *
     * @param bookingId unique booking identifier
     * @return {@link PaymentIntentResponse} containing bookingId, provider reference, and redirect/checkout URL
     * @throws IllegalStateException if booking not found, not a gateway mode booking, or cancelled
     */
    PaymentIntentResponse createGatewayIntent(UUID bookingId);

    /**
     * Processes a payment gateway callback/webhook.
     * <p>
     * Should:
     * <ul>
     *     <li>Verify webhook signature from the gateway</li>
     *     <li>Lookup the matching payment via reference</li>
     *     <li>Idempotently update payment and booking status</li>
     * </ul>
     *
     * @param callback the callback data from the payment gateway
     * @throws IllegalStateException if reference unknown or verification fails
     */
    void handleGatewayCallback(GatewayCallbackRequest callback);
}
