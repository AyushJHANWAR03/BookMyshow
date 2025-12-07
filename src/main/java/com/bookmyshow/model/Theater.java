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
public class Theater {
    private Long theaterId;
    private String name;
    private String location;

    @Builder.Default
    private List<Screen> screens = new ArrayList<>();

    public void addScreen(Screen screen) {
        this.screens.add(screen);
    }

    public void removeScreen(Screen screen) {
        this.screens.remove(screen);
    }

    public List<Show> getAvailableShows() {
        List<Show> availableShows = new ArrayList<>();
        for (Screen screen : screens) {
            availableShows.addAll(screen.getShows());
        }
        return availableShows;
    }
}
