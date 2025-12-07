package com.bookmyshow.service;

import com.bookmyshow.model.ShowSeat;
import com.bookmyshow.repository.ShowRepository;
import com.bookmyshow.repository.ShowSeatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SeatService {

    private final ShowSeatRepository showSeatRepository;
    private final ShowRepository showRepository;

    public List<ShowSeat> getAvailableSeatsByShowId(Long showId) {
        // Validate show exists
        showRepository.findById(showId)
                .orElseThrow(() -> new RuntimeException("Show not found with id: " + showId));

        return showSeatRepository.findAvailableSeatsByShowId(showId);
    }

    public List<ShowSeat> getAllSeatsByShowId(Long showId) {
        // Validate show exists
        showRepository.findById(showId)
                .orElseThrow(() -> new RuntimeException("Show not found with id: " + showId));

        return showSeatRepository.findByShowId(showId);
    }
}
