package com.bookmyshow.model;

import com.bookmyshow.enums.Role;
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
public class User {
    private Long userId;
    private String name;
    private String email;
    private String phone;
    private Role role;

    @Builder.Default
    private List<Booking> bookingHistory = new ArrayList<>();

    public void register() {
        // Registration logic
    }

    public void login() {
        // Login logic
    }

    public void updateProfile() {
        // Update profile logic
    }

    public List<Booking> getBookingHistory() {
        return this.bookingHistory;
    }
}
