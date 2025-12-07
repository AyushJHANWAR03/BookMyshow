package com.bookmyshow.model;

import com.bookmyshow.enums.SeatStatus;
import com.bookmyshow.enums.SeatType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Seat {
    private Long seatId;
    private Long screenId;
    private String seatNumber;
    private SeatType type;
    private Double price;
    private SeatStatus status;


    public void releaseSeat() {
        this.status = SeatStatus.AVAILABLE;
    }

    public void confirmBooking() {
        this.status = SeatStatus.BOOKED;
    }
}
