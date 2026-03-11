package com.nexus.notify.serviceImpl;

import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    public void sendOrderConfirmation(String orderId,
                                      String email) {

        System.out.println(
                "Email sent to " + email +
                        " for order: " + orderId
        );
    }
}
