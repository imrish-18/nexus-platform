package com.nexus.notify.adapter;

import com.nexus.notify.model.Notification;
import com.nexus.notify.model.NotificationEntity;
import com.nexus.notify.repository.NotificationRepositoryPort;
import com.nexus.notify.repository.SpringDataNotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class NotificationPersistenceAdapter
        implements NotificationRepositoryPort {

    private final SpringDataNotificationRepository repository;

    @Override
    public void save(Notification notification) {

        NotificationEntity entity = new NotificationEntity();

        entity.setNotificationId(notification.getNotificationId());
        entity.setOrderId(notification.getOrderId());
        entity.setUserId(notification.getUserId());
        entity.setEmail(notification.getEmail());
        entity.setStatus(notification.getStatus().name());

        repository.save(entity);
    }
}
