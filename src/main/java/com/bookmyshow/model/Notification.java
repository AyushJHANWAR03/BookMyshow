package com.bookmyshow.model;

import com.bookmyshow.enums.NotificationStatus;
import com.bookmyshow.enums.NotificationType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Notification {
    private Long notificationId;
    private Long userId;
    private String message;
    private NotificationType type;
    private NotificationStatus status;

    public boolean sendNotification() {
        // Send notification logic based on type (EMAIL/SMS)
        this.status = NotificationStatus.SENT;
        return true;
    }

    public NotificationStatus trackStatus() {
        return this.status;
    }
}
