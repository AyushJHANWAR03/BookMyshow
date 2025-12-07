package com.bookmyshow.service;

import com.bookmyshow.dto.BookingRequest;
import com.bookmyshow.dto.BookingResponse;
import com.bookmyshow.enums.BookingStatus;
import com.bookmyshow.enums.PaymentStatus;
import com.bookmyshow.enums.SeatStatus;
import com.bookmyshow.model.Booking;
import com.bookmyshow.model.Payment;
import com.bookmyshow.model.ShowSeat;
import com.bookmyshow.repository.BookingRepository;
import com.bookmyshow.repository.PaymentRepository;
import com.bookmyshow.repository.ShowRepository;
import com.bookmyshow.repository.ShowSeatRepository;
import com.bookmyshow.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final PaymentRepository paymentRepository;
    private final ShowSeatRepository showSeatRepository;
    private final ShowRepository showRepository;
    private final UserRepository userRepository;

    public BookingResponse bookSeats(BookingRequest request) {
        // 1. Validate user exists
        userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + request.getUserId()));

        // 2. Validate show exists
        showRepository.findById(request.getShowId())
                .orElseThrow(() -> new RuntimeException("Show not found with id: " + request.getShowId()));

        // 3. Get all seats for this show
        List<ShowSeat> showSeats = showSeatRepository.findByShowId(request.getShowId());

        // 4. Validate and collect seats to book
        List<ShowSeat> seatsToBook = new ArrayList<>();
        List<String> seatNumbers = new ArrayList<>();
        double totalAmount = 0.0;

        for (Long seatId : request.getSeatIds()) {
            ShowSeat showSeat = showSeats.stream()
                    .filter(s -> s.getSeatId().equals(seatId))
                    .findFirst()
                    .orElseThrow(() -> new RuntimeException("Seat " + seatId + " not found for this show"));

            // Check if seat is available
            if (showSeat.getStatus() != SeatStatus.AVAILABLE) {
                throw new RuntimeException("Seat " + showSeat.getSeatNumber() + " is already booked");
            }

            seatsToBook.add(showSeat);
            seatNumbers.add(showSeat.getSeatNumber());
            totalAmount += showSeat.getPrice();
        }

        // 5. Process payment
        Payment payment = Payment.builder()
                .amount(totalAmount)
                .status(PaymentStatus.PENDING)
                .method(request.getPaymentMethod())
                .build();

        // Simulate payment processing
        boolean paymentSuccess = payment.processPayment();

        if (!paymentSuccess) {
            throw new RuntimeException("Payment failed. Please try again.");
        }

        Payment savedPayment = paymentRepository.save(payment);

        // 6. Create booking
        Booking booking = Booking.builder()
                .userId(request.getUserId())
                .showId(request.getShowId())
                .seatIds(request.getSeatIds())
                .paymentId(savedPayment.getPaymentId())
                .status(BookingStatus.CONFIRMED)
                .build();

        Booking savedBooking = bookingRepository.save(booking);

        // 7. Update payment with booking id
        savedPayment.setBookingId(savedBooking.getBookingId());
        paymentRepository.save(savedPayment);

        // 8. Mark seats as booked
        for (ShowSeat seat : seatsToBook) {
            seat.setStatus(SeatStatus.BOOKED);
            showSeatRepository.save(seat);
        }

        // 9. Build response
        return BookingResponse.builder()
                .bookingId(savedBooking.getBookingId())
                .userId(savedBooking.getUserId())
                .showId(savedBooking.getShowId())
                .screenId(request.getScreenId())
                .seatNumbers(seatNumbers)
                .totalAmount(totalAmount)
                .bookingStatus(savedBooking.getStatus())
                .paymentStatus(savedPayment.getStatus())
                .paymentId(savedPayment.getPaymentId())
                .bookingTime(LocalDateTime.now())
                .build();
    }

    public BookingResponse getBookingById(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + bookingId));

        Payment payment = paymentRepository.findByBookingId(bookingId).orElse(null);

        // Get seat numbers
        List<ShowSeat> showSeats = showSeatRepository.findByShowId(booking.getShowId());
        List<String> seatNumbers = showSeats.stream()
                .filter(s -> booking.getSeatIds().contains(s.getSeatId()))
                .map(ShowSeat::getSeatNumber)
                .toList();

        return BookingResponse.builder()
                .bookingId(booking.getBookingId())
                .userId(booking.getUserId())
                .showId(booking.getShowId())
                .seatNumbers(seatNumbers)
                .totalAmount(payment != null ? payment.getAmount() : 0.0)
                .bookingStatus(booking.getStatus())
                .paymentStatus(payment != null ? payment.getStatus() : null)
                .paymentId(payment != null ? payment.getPaymentId() : null)
                .build();
    }

    public List<BookingResponse> getBookingsByUserId(Long userId) {
        List<Booking> bookings = bookingRepository.findByUserId(userId);
        List<BookingResponse> responses = new ArrayList<>();

        for (Booking booking : bookings) {
            responses.add(getBookingById(booking.getBookingId()));
        }

        return responses;
    }

    public BookingResponse cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + bookingId));

        if (booking.getStatus() == BookingStatus.CANCELED) {
            throw new RuntimeException("Booking is already cancelled");
        }

        // 1. Release seats
        List<ShowSeat> showSeats = showSeatRepository.findByShowId(booking.getShowId());
        for (ShowSeat seat : showSeats) {
            if (booking.getSeatIds().contains(seat.getSeatId())) {
                seat.setStatus(SeatStatus.AVAILABLE);
                showSeatRepository.save(seat);
            }
        }

        // 2. Refund payment
        Payment payment = paymentRepository.findByBookingId(bookingId).orElse(null);
        if (payment != null) {
            payment.refund();
            paymentRepository.save(payment);
        }

        // 3. Cancel booking
        booking.setStatus(BookingStatus.CANCELED);
        bookingRepository.save(booking);

        return getBookingById(bookingId);
    }
}
