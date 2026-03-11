package com.nexus.notify.serviceImpl;

import com.nexus.notify.model.Notification;
import com.nexus.notify.repository.NotificationRepositoryPort;
import com.nexus.notify.service.EmailSenderPort;
import com.nexus.notify.service.SendNotificationUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SendNotificationService
        implements SendNotificationUseCase {

    private final EmailSenderPort emailSender;
    private final NotificationRepositoryPort repository;

    @Override
    public void sendEmail(String orderId,
                          String userId,
                          String email) {

        Notification notification =
                new Notification(
                        UUID.randomUUID().toString(),
                        orderId,
                        userId,
                        email
                );

        emailSender.sendEmail(
                email,
                "Order Confirmed",
                "Your order " + orderId + " has been successfully placed."
        );

        notification.markSent();

        repository.save(notification);
    }
}
