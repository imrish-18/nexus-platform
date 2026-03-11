package com.nexus.notify.service;

public interface SendNotificationUseCase {

    void sendEmail(String orderId,
                   String userId,
                   String email);
}
