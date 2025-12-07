package com.bookmyshow.model;

import com.bookmyshow.enums.PaymentMethod;
import com.bookmyshow.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Payment {
    private Long paymentId;
    private Long bookingId;
    private Double amount;
    private PaymentStatus status;
    private PaymentMethod method;

    public boolean processPayment() {
        // Payment processing logic
        this.status = PaymentStatus.COMPLETED;
        return true;
    }

    public boolean refund() {
        if (this.status == PaymentStatus.COMPLETED) {
            this.status = PaymentStatus.REFUNDED;
            return true;
        }
        return false;
    }
}
