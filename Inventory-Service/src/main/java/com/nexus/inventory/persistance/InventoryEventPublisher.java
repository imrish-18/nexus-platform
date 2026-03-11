package com.nexus.inventory.persistance;

import com.nexus.inventory.data.InventoryFailedEvent;
import com.order.domain.dto.InventoryReservedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InventoryEventPublisher {

    private final KafkaTemplate<String,Object> kafkaTemplate;

    public void publishInventoryReserved(String orderId){

        InventoryReservedEvent event =
                new InventoryReservedEvent();

        event.setOrderId(orderId);

        kafkaTemplate.send(
                "inventory.reserved.v1",
                orderId,
                event
        );
    }

    public void publishInventoryFailed(String orderId){

        InventoryFailedEvent event =
                new InventoryFailedEvent();

        event.setOrderId(orderId);

        kafkaTemplate.send(
                "inventory.failed.v1",
                orderId,
                event
        );
    }
}