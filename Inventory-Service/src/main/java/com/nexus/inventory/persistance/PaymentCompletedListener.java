package com.nexus.inventory.persistance;

import com.nexus.inventory.service.ReserveInventoryUseCase;
import com.order.domain.dto.PaymentCompletedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentCompletedListener {

    private final ReserveInventoryUseCase reserveInventory;

    @KafkaListener(
            topics="payment.completed.v1",
            groupId="inventory-service-group")
    public void handle(PaymentCompletedEvent event){

        reserveInventory.reserveInventory(
                event.getOrderId(),
                event.getProductId()
        );
    }
}