package com.bookmyshow.repository;

import com.bookmyshow.model.Show;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ShowRepository {

    private final Map<Long, Show> showStorage = new HashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public Show save(Show show) {
        if (show.getShowId() == null) {
            show.setShowId(idCounter.getAndIncrement());
        }
        showStorage.put(show.getShowId(), show);
        return show;
    }

    public Optional<Show> findById(Long id) {
        return Optional.ofNullable(showStorage.get(id));
    }

    public List<Show> findAll() {
        return new ArrayList<>(showStorage.values());
    }

    public List<Show> findByTheaterId(Long theaterId) {
        return showStorage.values().stream()
                .filter(show -> show.getTheaterId().equals(theaterId))
                .toList();
    }

    public void deleteById(Long id) {
        showStorage.remove(id);
    }
}
