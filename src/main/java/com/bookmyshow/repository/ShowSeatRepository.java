package com.bookmyshow.repository;

import com.bookmyshow.enums.SeatStatus;
import com.bookmyshow.model.ShowSeat;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ShowSeatRepository {

    private final Map<Long, ShowSeat> showSeatStorage = new HashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public ShowSeat save(ShowSeat showSeat) {
        if (showSeat.getShowSeatId() == null) {
            showSeat.setShowSeatId(idCounter.getAndIncrement());
        }
        showSeatStorage.put(showSeat.getShowSeatId(), showSeat);
        return showSeat;
    }

    public Optional<ShowSeat> findById(Long id) {
        return Optional.ofNullable(showSeatStorage.get(id));
    }

    public List<ShowSeat> findByShowId(Long showId) {
        return showSeatStorage.values().stream()
                .filter(showSeat -> showSeat.getShowId().equals(showId))
                .toList();
    }

    public List<ShowSeat> findAvailableSeatsByShowId(Long showId) {
        return showSeatStorage.values().stream()
                .filter(showSeat -> showSeat.getShowId().equals(showId))
                .filter(showSeat -> showSeat.getStatus() == SeatStatus.AVAILABLE)
                .toList();
    }

    public List<ShowSeat> findAll() {
        return new ArrayList<>(showSeatStorage.values());
    }
}
