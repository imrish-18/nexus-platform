package com.nexus.notify.model;

import lombok.Getter;

@Getter
public class Notification {

    private String notificationId;
    private String orderId;
    private String userId;
    private String email;
    private NotificationStatus status;

    public Notification(String notificationId,
                        String orderId,
                        String userId,
                        String email) {

        this.notificationId = notificationId;
        this.orderId = orderId;
        this.userId = userId;
        this.email = email;
        this.status = NotificationStatus.PENDING;
    }

    public void markSent() {
        this.status = NotificationStatus.SENT;
    }
}
