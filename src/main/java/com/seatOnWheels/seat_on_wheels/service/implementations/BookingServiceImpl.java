package com.seatOnWheels.seat_on_wheels.service.implementations;



import com.seatOnWheels.seat_on_wheels.dto.bookingdtos.OfflineBookingRequest;
import com.seatOnWheels.seat_on_wheels.dto.bookingdtos.OnlineBookingRequest;
import com.seatOnWheels.seat_on_wheels.dto.bookingdtos.PassengerRequest;
import com.seatOnWheels.seat_on_wheels.entity.*;
import com.seatOnWheels.seat_on_wheels.enums.*;
import com.seatOnWheels.seat_on_wheels.exception.ResourceNotFoundException;
import com.seatOnWheels.seat_on_wheels.repository.*;
import com.seatOnWheels.seat_on_wheels.service.interfaces.BookingService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

import static com.seatOnWheels.seat_on_wheels.util.Constants.CUSTOMER_ROLE;
import static com.seatOnWheels.seat_on_wheels.util.Constants.TRIP_ENTITY;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final TripRepository tripRepo;
    private final CustomerRepository customerRepo;
    private final OwnerRepository ownerRepo;
    private final TripSeatRepository tripSeatRepo;
    private final BookingRepository bookingRepo;
    private final PassengerRepository passengerRepo;
    private final PaymentRepository paymentRepo;

    @Transactional
    public Booking createCustomerBooking(OnlineBookingRequest req) {
        bookingRepo.findByIdempotencyKey(req.idempotencyKey()).ifPresent(b -> {
            throw new IllegalStateException("Duplicate booking attempt (Idempotency-Key)");
        });

        Trip trip = tripRepo.findById(req.tripId()).orElseThrow(() -> new ResourceNotFoundException(TRIP_ENTITY,"id", req.tripId()));

        Customer customer = customerRepo.findById(req.customerId()).orElseThrow(() -> new ResourceNotFoundException(CUSTOMER_ROLE,"id", req.customerId()));

        List<String> seatCodes = req.passengers().stream().map(PassengerRequest::seatCode).toList();


        List<TripSeat> seats = tripSeatRepo.lockSeats(req.tripId(), seatCodes);
        if (seats.size() != seatCodes.size()) throw new IllegalStateException("Some seats not found for this trip");
        for (TripSeat s : seats) {
            if (!s.isAvailable()) throw new IllegalStateException("Seat already taken: " + s.getSeatCode());
            s.setAvailable(false);
        }

        double total = seats.size() * trip.getPricePerSeat();

        Booking booking = Booking.builder()
                .trip(trip)
                .customer(customer)
                .bookedBy(BookedBy.CUSTOMER)
                .status(BookingStatus.PENDING)
                .paymentStatus(PaymentStatus.PENDING)
                .paymentMode(PaymentMode.GATEWAY)
                .totalAmount(total)
                .idempotencyKey(req.idempotencyKey())
                .build();
        bookingRepo.saveAndFlush(booking);x

        Map<String, TripSeat> byCode = seats.stream().collect(Collectors.toMap(TripSeat::getSeatCode, s -> s));
        List<Passenger> passengers = new ArrayList<>();
        for (PassengerRequest pr : req.passengers()) {
            Passenger p = Passenger.builder()
                    .name(pr.name())
                    .age(pr.age())
                    .gender(pr.gender())
                    .tripSeat(byCode.get(pr.seatCode()))
                    .booking(booking)
                    .build();
            passengers.add(p);
        }
        passengerRepo.saveAll(passengers);

        Payment payment = Payment.builder()
                .booking(booking)
                .status(PaymentStatus.PENDING)
                .mode(PaymentMode.GATEWAY)
                .amount(total)
                .build();
        paymentRepo.save(payment);

        return booking;
    }

    // OWNER OFFLINE BOOKING (Cash now or later)
    @Transactional
    public Booking createOwnerBooking(OfflineBookingRequest req) {
        bookingRepo.findByIdempotencyKey(req.idempotencyKey()).ifPresent(b -> {
            throw new IllegalStateException("Duplicate booking attempt (Idempotency-Key)");
        });

        Trip trip = tripRepo.findById(req.tripId()).orElseThrow(() -> new NoSuchElementException("Trip not found"));
        Owner owner = ownerRepo.findById(req.ownerId()).orElseThrow(() -> new NoSuchElementException("Owner not found"));

        List<String> seatCodes = req.passengers().stream().map(PassengerRequest::seatCode).toList();

        List<TripSeat> seats = tripSeatRepo.lockSeats(req.tripId(), seatCodes); // DB row locks[6][12][17][19]
        if (seats.size() != seatCodes.size()) throw new IllegalStateException("Some seats not found");
        for (TripSeat s : seats) {
            if (!s.isAvailable()) throw new IllegalStateException("Seat already taken: " + s.getSeatCode());
            s.setAvailable(false);
        }

        double total = seats.size() * trip.getPricePerSeat();

        Booking booking = Booking.builder()
                .trip(trip)
                .bookedBy(BookedBy.OWNER)
                .paymentMode(PaymentMode.CASH)
                .paymentStatus(req.cashCollectedNow() ? PaymentStatus.PAID : PaymentStatus.PENDING)
                .status(req.cashCollectedNow() ? BookingStatus.CONFIRMED : BookingStatus.PENDING)
                .totalAmount(total)
                .idempotencyKey(req.idempotencyKey())
                .build();
        bookingRepo.saveAndFlush(booking);

        Map<String, TripSeat> byCode = seats.stream().collect(Collectors.toMap(TripSeat::getSeatCode, s -> s));
        List<Passenger> passengers = new ArrayList<>();
        for (PassengerRequest pr : req.passengers()) {
            Passenger p = Passenger.builder()
                    .name(pr.name())
                    .age(pr.age())
                    .gender(pr.gender())
                    .tripSeat(byCode.get(pr.seatCode()))
                    .booking(booking)
                    .build();
            passengers.add(p);
        }
        passengerRepo.saveAll(passengers);

        Payment payment = Payment.builder()
                .booking(booking)
                .mode(PaymentMode.CASH)
                .amount(total)
                .status(req.cashCollectedNow() ? PaymentStatus.PAID : PaymentStatus.PENDING)
                .reference(req.cashCollectedNow() ? ("CASH-" + booking.getId()) : ("CASH-PENDING-" + booking.getId()))
                .build();
        paymentRepo.save(payment);

        return booking;
    }

    // OWNER marks cash collected later
    @Transactional
    public Booking markCashCollected(UUID bookingId) {
        Booking booking = bookingRepo.findById(bookingId).orElseThrow(() -> new NoSuchElementException("Booking not found"));
        if (booking.getPaymentMode() != PaymentMode.CASH) throw new IllegalStateException("Not a cash booking");
        if (booking.getStatus() == BookingStatus.CANCELLED) throw new IllegalStateException("Booking is cancelled");
        if (booking.getPaymentStatus() == PaymentStatus.PAID) return booking; // idempotent

        List<Payment> payments = paymentRepo.findByBookingId(bookingId);
        Payment cash = payments.stream()
                .filter(p -> p.getMode() == PaymentMode.CASH)
                .findFirst().orElseThrow(() -> new IllegalStateException("Payment record missing"));
        cash.setStatus(PaymentStatus.PAID);
        cash.setReference("CASH-" + booking.getId());
        paymentRepo.save(cash);

        booking.setPaymentStatus(PaymentStatus.PAID);
        booking.setStatus(BookingStatus.CONFIRMED);
        return bookingRepo.save(booking);
    }

    // Cancel booking and release seats
    @Transactional
    public Booking cancelBooking(UUID bookingId) {
        Booking booking = bookingRepo.findById(bookingId).orElseThrow(() -> new NoSuchElementException("Booking not found"));
        if (booking.getStatus() == BookingStatus.CANCELLED) return booking;

        // Release seats
        for (Passenger p : booking.getPassengers()) {
            TripSeat seat = p.getTripSeat();
            seat.setAvailable(true);
        }
        booking.setStatus(BookingStatus.CANCELLED);
        return bookingRepo.save(booking);
    }

}
