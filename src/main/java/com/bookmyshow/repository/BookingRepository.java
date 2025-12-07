package com.bookmyshow.repository;

import com.bookmyshow.model.Booking;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class BookingRepository {

    private final Map<Long, Booking> bookingStorage = new HashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public Booking save(Booking booking) {
        if (booking.getBookingId() == null) {
            booking.setBookingId(idCounter.getAndIncrement());
        }
        bookingStorage.put(booking.getBookingId(), booking);
        return booking;
    }

    public Optional<Booking> findById(Long id) {
        return Optional.ofNullable(bookingStorage.get(id));
    }

    public List<Booking> findByUserId(Long userId) {
        return bookingStorage.values().stream()
                .filter(booking -> booking.getUserId().equals(userId))
                .toList();
    }

    public List<Booking> findAll() {
        return new ArrayList<>(bookingStorage.values());
    }
}
