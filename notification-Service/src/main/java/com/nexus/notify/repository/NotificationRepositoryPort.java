package com.nexus.notify.repository;

import com.nexus.notify.model.Notification;

public interface NotificationRepositoryPort {

    void save(Notification notification);
}
