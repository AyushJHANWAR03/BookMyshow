package com.bookmyshow.repository;

import com.bookmyshow.model.Movie;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class MovieRepository {

    private final Map<Long, Movie> movieStorage = new HashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public Movie save(Movie movie) {
        if (movie.getMovieId() == null) {
            movie.setMovieId(idCounter.getAndIncrement());
        }
        movieStorage.put(movie.getMovieId(), movie);
        return movie;
    }

    public Optional<Movie> findById(Long id) {
        return Optional.ofNullable(movieStorage.get(id));
    }

    public List<Movie> findAll() {
        return new ArrayList<>(movieStorage.values());
    }

    public void deleteById(Long id) {
        movieStorage.remove(id);
    }
}
