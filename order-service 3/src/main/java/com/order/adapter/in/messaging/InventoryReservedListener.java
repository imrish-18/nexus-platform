package com.order.adapter.in.messaging;

import com.order.application.service.OrderSagaService;
import com.order.domain.dto.InventoryReservedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InventoryReservedListener {

    private final OrderSagaService sagaService;

    @KafkaListener(
            topics="inventory.reserved.v1",
            groupId="order-service-group")
    public void handle(InventoryReservedEvent event){

        sagaService.handleInventoryReserved(event);
    }
}
