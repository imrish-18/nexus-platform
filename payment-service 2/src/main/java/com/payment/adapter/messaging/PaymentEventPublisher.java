package com.payment.adapter.messaging;

import com.order.domain.dto.PaymentCompletedEvent;
import com.order.domain.dto.PaymentFailedEvent;
import com.payment.model.Payment;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentEventPublisher {

    private final KafkaTemplate<String,Object> kafkaTemplate;

    public void publishPaymentCompleted(Payment payment){

        PaymentCompletedEvent event =
                new PaymentCompletedEvent();

        event.setOrderId(payment.getOrderId());

        kafkaTemplate.send(
                "payment.completed.v1",
                payment.getOrderId(),
                event
        );
    }

    public void publishPaymentFailed(Payment payment){

        PaymentFailedEvent event =
                new PaymentFailedEvent();

        event.setOrderId(payment.getOrderId());

        kafkaTemplate.send(
                "payment.failed.v1",
                payment.getOrderId(),
                event
        );
    }
}
