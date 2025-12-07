package com.bookmyshow.model;

import com.bookmyshow.enums.SeatStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShowSeat {
    private Long showSeatId;
    private Long showId;
    private Long screenId;
    private Long seatId;
    private String seatNumber;
    private Double price;
    private SeatStatus status;
}
