package com.bookmyshow.dto;

import com.bookmyshow.enums.BookingStatus;
import com.bookmyshow.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookingResponse {
    private Long bookingId;
    private Long userId;
    private Long showId;
    private Long screenId;
    private List<String> seatNumbers;
    private Double totalAmount;
    private BookingStatus bookingStatus;
    private PaymentStatus paymentStatus;
    private Long paymentId;
    private LocalDateTime bookingTime;
}
