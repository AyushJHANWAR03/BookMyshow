package com.bookmyshow.repository;

import com.bookmyshow.model.Seat;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class SeatRepository {

    private final Map<Long, Seat> seatStorage = new HashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public Seat save(Seat seat) {
        if (seat.getSeatId() == null) {
            seat.setSeatId(idCounter.getAndIncrement());
        }
        seatStorage.put(seat.getSeatId(), seat);
        return seat;
    }

    public Optional<Seat> findById(Long id) {
        return Optional.ofNullable(seatStorage.get(id));
    }

    public List<Seat> findAll() {
        return new ArrayList<>(seatStorage.values());
    }

    public List<Seat> findByScreenId(Long screenId) {
        return seatStorage.values().stream()
                .filter(seat -> seat.getScreenId().equals(screenId))
                .toList();
    }

    public void deleteById(Long id) {
        seatStorage.remove(id);
    }
}
