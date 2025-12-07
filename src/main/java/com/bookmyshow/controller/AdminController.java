package com.bookmyshow.controller;

import com.bookmyshow.dto.CreateShowRequest;
import com.bookmyshow.enums.Role;
import com.bookmyshow.model.Movie;
import com.bookmyshow.model.Show;
import com.bookmyshow.model.Theater;
import com.bookmyshow.model.User;
import com.bookmyshow.service.MovieService;
import com.bookmyshow.service.ShowService;
import com.bookmyshow.service.TheaterService;
import com.bookmyshow.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final TheaterService theaterService;
    private final MovieService movieService;
    private final ShowService showService;
    private final UserService userService;

    // Helper method to check if user is admin
    private void validateAdmin(Long userId) {
        User user = userService.getUserById(userId);
        if (user.getRole() != Role.ADMIN) {
            throw new RuntimeException("Access denied. Only ADMIN can perform this action.");
        }
    }

    // ========== THEATER APIs ==========

    @PostMapping("/theaters")
    public ResponseEntity<Theater> addTheater(@RequestHeader("userId") Long userId,
                                               @RequestBody Theater theater) {
        validateAdmin(userId);
        return new ResponseEntity<>(theaterService.addTheater(theater), HttpStatus.CREATED);
    }

    @GetMapping("/theaters")
    public ResponseEntity<List<Theater>> getAllTheaters(@RequestHeader("userId") Long userId) {
        validateAdmin(userId);
        return ResponseEntity.ok(theaterService.getAllTheaters());
    }

    @GetMapping("/theaters/{id}")
    public ResponseEntity<Theater> getTheaterById(@RequestHeader("userId") Long userId,
                                                   @PathVariable Long id) {
        validateAdmin(userId);
        return ResponseEntity.ok(theaterService.getTheaterById(id));
    }

    // ========== MOVIE APIs ==========

    @PostMapping("/movies")
    public ResponseEntity<Movie> addMovie(@RequestHeader("userId") Long userId,
                                           @RequestBody Movie movie) {
        validateAdmin(userId);
        return new ResponseEntity<>(movieService.addMovie(movie), HttpStatus.CREATED);
    }

    @GetMapping("/movies")
    public ResponseEntity<List<Movie>> getAllMovies(@RequestHeader("userId") Long userId) {
        validateAdmin(userId);
        return ResponseEntity.ok(movieService.getAllMovies());
    }

    @GetMapping("/movies/{id}")
    public ResponseEntity<Movie> getMovieById(@RequestHeader("userId") Long userId,
                                               @PathVariable Long id) {
        validateAdmin(userId);
        return ResponseEntity.ok(movieService.getMovieById(id));
    }

    // ========== SHOW APIs ==========

    @PostMapping("/shows")
    public ResponseEntity<Show> createShow(@RequestHeader("userId") Long userId,
                                            @RequestBody CreateShowRequest request) {
        validateAdmin(userId);
        return new ResponseEntity<>(showService.createShow(request), HttpStatus.CREATED);
    }

    @GetMapping("/shows")
    public ResponseEntity<List<Show>> getAllShows(@RequestHeader("userId") Long userId) {
        validateAdmin(userId);
        return ResponseEntity.ok(showService.getAllShows());
    }
}
