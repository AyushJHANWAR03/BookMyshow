package com.bookmyshow.model;

import com.bookmyshow.enums.BookingStatus;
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
public class Booking {
    private Long bookingId;
    private Long userId;
    private Long showId;
    private Long paymentId;
    private BookingStatus status;

    @Builder.Default
    private List<Long> seatIds = new ArrayList<>();

    public void initiateBooking() {
        this.status = BookingStatus.PENDING;
    }

    public void confirmBooking() {
        this.status = BookingStatus.CONFIRMED;
    }

    public void cancelBooking() {
        this.status = BookingStatus.CANCELED;
    }
}
