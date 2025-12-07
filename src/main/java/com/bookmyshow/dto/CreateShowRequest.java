package com.bookmyshow.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateShowRequest {
    private Long movieId;
    private Long theaterId;
    private Long screenId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Integer totalSeats;      // e.g., 100
    private Double seatPrice;        // base price per seat
}
