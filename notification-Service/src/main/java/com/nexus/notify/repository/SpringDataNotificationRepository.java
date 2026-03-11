package com.nexus.notify.repository;

import com.nexus.notify.model.NotificationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataNotificationRepository
        extends JpaRepository<NotificationEntity, String> {
}
