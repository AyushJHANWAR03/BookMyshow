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
public class ShowResponse {
    private Long showId;
    private Long screenId;
    private String movieTitle;
    private String theaterName;
    private String city;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Integer availableSeats;
}
