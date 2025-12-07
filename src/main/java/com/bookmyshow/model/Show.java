package com.bookmyshow.model;

import com.bookmyshow.enums.SeatStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Show {
    private Long showId;
    private Long movieId;
    private Long theaterId;
    private Long screenId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    @Builder.Default
    private List<Seat> seats = new ArrayList<>();

    public List<Seat> getAvailableSeats() {
        return seats.stream()
                .filter(seat -> seat.getStatus() == SeatStatus.AVAILABLE)
                .toList();
    }

    public boolean bookSeats(List<Long> seatIds) {
        for (Seat seat : seats) {
            if (seatIds.contains(seat.getSeatId())) {
                if (seat.getStatus() != SeatStatus.AVAILABLE) {
                    return false;
                }
            }
        }
        for (Seat seat : seats) {
            if (seatIds.contains(seat.getSeatId())) {
                seat.confirmBooking();
            }
        }
        return true;
    }
}
