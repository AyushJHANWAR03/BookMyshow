package com.bookmyshow.repository;

import com.bookmyshow.model.Theater;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TheaterRepository {

    private final Map<Long, Theater> theaterStorage = new HashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public Theater save(Theater theater) {
        if (theater.getTheaterId() == null) {
            theater.setTheaterId(idCounter.getAndIncrement());
        }
        theaterStorage.put(theater.getTheaterId(), theater);
        return theater;
    }

    public Optional<Theater> findById(Long id) {
        return Optional.ofNullable(theaterStorage.get(id));
    }

    public List<Theater> findAll() {
        return new ArrayList<>(theaterStorage.values());
    }

    public List<Theater> findByCity(String city) {
        return theaterStorage.values().stream()
                .filter(theater -> theater.getLocation().equalsIgnoreCase(city))
                .toList();
    }

    public void deleteById(Long id) {
        theaterStorage.remove(id);
    }
}
