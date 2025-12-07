package com.bookmyshow.repository;

import com.bookmyshow.model.Payment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class PaymentRepository {

    private final Map<Long, Payment> paymentStorage = new HashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public Payment save(Payment payment) {
        if (payment.getPaymentId() == null) {
            payment.setPaymentId(idCounter.getAndIncrement());
        }
        paymentStorage.put(payment.getPaymentId(), payment);
        return payment;
    }

    public Optional<Payment> findById(Long id) {
        return Optional.ofNullable(paymentStorage.get(id));
    }

    public Optional<Payment> findByBookingId(Long bookingId) {
        return paymentStorage.values().stream()
                .filter(payment -> payment.getBookingId().equals(bookingId))
                .findFirst();
    }

    public List<Payment> findAll() {
        return new ArrayList<>(paymentStorage.values());
    }
}
