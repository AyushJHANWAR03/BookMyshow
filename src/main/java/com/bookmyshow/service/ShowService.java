package com.bookmyshow.service;

import com.bookmyshow.dto.CreateShowRequest;
import com.bookmyshow.dto.ShowResponse;
import com.bookmyshow.enums.SeatStatus;
import com.bookmyshow.model.Movie;
import com.bookmyshow.model.Show;
import com.bookmyshow.model.ShowSeat;
import com.bookmyshow.model.Theater;
import com.bookmyshow.repository.MovieRepository;
import com.bookmyshow.repository.ShowRepository;
import com.bookmyshow.repository.ShowSeatRepository;
import com.bookmyshow.repository.TheaterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ShowService {

    private final ShowRepository showRepository;
    private final TheaterRepository theaterRepository;
    private final MovieRepository movieRepository;
    private final ShowSeatRepository showSeatRepository;

    public Show createShow(CreateShowRequest request) {
        // Validate movie exists
        movieRepository.findById(request.getMovieId())
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + request.getMovieId()));

        // Validate theater exists
        theaterRepository.findById(request.getTheaterId())
                .orElseThrow(() -> new RuntimeException("Theater not found with id: " + request.getTheaterId()));

        Show show = Show.builder()
                .movieId(request.getMovieId())
                .theaterId(request.getTheaterId())
                .screenId(request.getScreenId())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .build();

        Show savedShow = showRepository.save(show);

        // Create seats for this show
        int totalSeats = request.getTotalSeats() != null ? request.getTotalSeats() : 50;
        double seatPrice = request.getSeatPrice() != null ? request.getSeatPrice() : 200.0;

        for (int i = 1; i <= totalSeats; i++) {
            ShowSeat showSeat = ShowSeat.builder()
                    .showId(savedShow.getShowId())
                    .screenId(request.getScreenId())
                    .seatId((long) i)
                    .seatNumber("S" + i)
                    .price(seatPrice)
                    .status(SeatStatus.AVAILABLE)
                    .build();
            showSeatRepository.save(showSeat);
        }

        return savedShow;
    }

    public List<ShowResponse> getShowsByCity(String city) {
        List<ShowResponse> showResponses = new ArrayList<>();

        // Get all theaters in the city
        List<Theater> theatersInCity = theaterRepository.findByCity(city);

        for (Theater theater : theatersInCity) {
            // Get all shows for this theater
            List<Show> shows = showRepository.findByTheaterId(theater.getTheaterId());

            for (Show show : shows) {
                // Get movie details
                Movie movie = movieRepository.findById(show.getMovieId()).orElse(null);
                int availableSeats = showSeatRepository.findAvailableSeatsByShowId(show.getShowId()).size();

                ShowResponse response = ShowResponse.builder()
                        .showId(show.getShowId())
                        .screenId(show.getScreenId())
                        .movieTitle(movie != null ? movie.getTitle() : "Unknown")
                        .theaterName(theater.getName())
                        .city(theater.getLocation())
                        .startTime(show.getStartTime())
                        .endTime(show.getEndTime())
                        .availableSeats(availableSeats)
                        .build();

                showResponses.add(response);
            }
        }

        return showResponses;
    }

    public List<ShowResponse> getShowsByMovieAndCity(Long movieId, String city) {
        List<ShowResponse> showResponses = new ArrayList<>();

        // Validate movie exists
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + movieId));

        // Get all theaters in the city
        List<Theater> theatersInCity = theaterRepository.findByCity(city);

        for (Theater theater : theatersInCity) {
            // Get all shows for this theater
            List<Show> shows = showRepository.findByTheaterId(theater.getTheaterId());

            for (Show show : shows) {
                // Filter by movieId
                if (show.getMovieId().equals(movieId)) {
                    int availableSeats = showSeatRepository.findAvailableSeatsByShowId(show.getShowId()).size();

                    ShowResponse response = ShowResponse.builder()
                            .showId(show.getShowId())
                            .screenId(show.getScreenId())
                            .movieTitle(movie.getTitle())
                            .theaterName(theater.getName())
                            .city(theater.getLocation())
                            .startTime(show.getStartTime())
                            .endTime(show.getEndTime())
                            .availableSeats(availableSeats)
                            .build();

                    showResponses.add(response);
                }
            }
        }

        return showResponses;
    }

    public List<Show> getAllShows() {
        return showRepository.findAll();
    }

    public Show getShowById(Long id) {
        return showRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Show not found with id: " + id));
    }
}
