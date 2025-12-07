package com.bookmyshow.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Screen {
    private Long screenId;
    private Long theaterId;
    private String name;
    private Integer capacity;

    @Builder.Default
    private List<Seat> seats = new ArrayList<>();

    @Builder.Default
    private List<Show> shows = new ArrayList<>();

    public List<Seat> getSeats() {
        return this.seats;
    }

    public void addSeat(Seat seat) {
        this.seats.add(seat);
    }

    public List<Show> getShows() {
        return this.shows;
    }
}
