package com.order.adapter.in.messaging;

import com.order.application.service.OrderSagaService;
import com.order.domain.dto.PaymentFailedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentFailedListener {

    private final OrderSagaService sagaService;

    @KafkaListener(
            topics="payment.failed.v1",
            groupId="order-service-group")
    public void handle(PaymentFailedEvent event){

        sagaService.handlePaymentFailed(event);
    }
}
