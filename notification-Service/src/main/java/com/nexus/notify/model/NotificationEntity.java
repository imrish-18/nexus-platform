package com.nexus.notify.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "notifications")
@Data
public class NotificationEntity {

    @Id
    private String notificationId;

    private String orderId;

    private String userId;

    private String email;

    private String status;
}
