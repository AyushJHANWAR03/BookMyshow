package com.bookmyshow.controller;

import com.bookmyshow.model.ShowSeat;
import com.bookmyshow.service.SeatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seats")
@RequiredArgsConstructor
public class SeatController {

    private final SeatService seatService;

    @GetMapping("/show/{showId}/available")
    public ResponseEntity<List<ShowSeat>> getAvailableSeats(@PathVariable Long showId) {
        return ResponseEntity.ok(seatService.getAvailableSeatsByShowId(showId));
    }

    @GetMapping("/show/{showId}")
    public ResponseEntity<List<ShowSeat>> getAllSeats(@PathVariable Long showId) {
        return ResponseEntity.ok(seatService.getAllSeatsByShowId(showId));
    }
}
