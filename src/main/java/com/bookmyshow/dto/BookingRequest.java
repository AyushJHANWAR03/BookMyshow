package com.bookmyshow.dto;

import com.bookmyshow.enums.PaymentMethod;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookingRequest {
    private Long userId;
    private Long showId;
    private Long screenId;
    private List<Long> seatIds;
    private PaymentMethod paymentMethod;
}
