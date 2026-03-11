package com.payment.adapter.messaging;


import com.order.domain.dto.OrderCreatedEvent;
import com.payment.port.in.ProcessPaymentUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderCreatedListener {

    private  final ProcessPaymentUseCase processPaymentUseCase;

    @KafkaListener(
topics = "order.created.v1",
            groupId = "order.created.v1")
    public void handle(OrderCreatedEvent event){
        processPaymentUseCase.processPayment(event.getOrderId(), event.getAmount());

    }
}
