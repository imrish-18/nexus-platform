package com.nexus.notify.messaging;

import com.nexus.inventory.data.InventoryReservedEvent;
import com.nexus.notify.serviceImpl.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InventoryReservedListener {

    private final NotificationService notificationService;

    @KafkaListener(
            topics = "inventory.reserved.v1",
            groupId = "notification-service-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void handle(InventoryReservedEvent event) {

        notificationService.sendOrderConfirmation(
                event.getOrderId(),
                event.getEmail()
        );
    }
}
