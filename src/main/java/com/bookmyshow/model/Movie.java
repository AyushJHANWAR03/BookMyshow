package com.bookmyshow.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Movie {
    private Long movieId;
    private String title;
    private String genre;
    private String language;
    private Integer duration; // in minutes
    private Double rating;
}
