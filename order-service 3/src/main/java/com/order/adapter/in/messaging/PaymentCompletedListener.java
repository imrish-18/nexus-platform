package com.order.adapter.in.messaging;

import com.order.application.service.OrderSagaService;
import com.order.domain.dto.PaymentCompletedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentCompletedListener {

    private final OrderSagaService sagaService;

    @KafkaListener(
            topics="payment.completed.v1",
            groupId="order-service-group")
    public void handle(PaymentCompletedEvent event){

        sagaService.handlePaymentCompleted(event);
    }
}
