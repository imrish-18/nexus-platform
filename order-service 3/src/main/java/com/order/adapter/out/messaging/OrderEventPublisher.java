package com.order.adapter.out.messaging;

import com.order.domain.dto.OrderCreatedEvent;
import com.order.domain.model.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderEventPublisher {

    private final KafkaTemplate<String,Object> kafkaTemplate;

    public void publishOrderCreated(Order order){

        OrderCreatedEvent event = new OrderCreatedEvent();

        event.setOrderId(order.getOrderId());
        event.setUserId(order.getUserId());
        event.setProductId(order.getProductId());
        event.setAmount(order.getAmount());

        kafkaTemplate.send(
                "order.created.v1",
                order.getOrderId(),
                event
        );
    }
}
