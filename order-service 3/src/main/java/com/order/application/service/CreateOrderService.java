package com.order.application.service;

import com.order.adapter.out.messaging.OrderEventPublisher;
import com.order.domain.model.Order;
import com.order.domain.port.in.CreateOrderUseCase;
import com.order.domain.port.out.OrderRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CreateOrderService
        implements CreateOrderUseCase {

    private final OrderRepositoryPort repository;
    private final OrderEventPublisher publisher;

    @Override
    public String createOrder(String userId,
                              String productId,
                              double amount) {

        String orderId = UUID.randomUUID().toString();

        Order order =
                new Order(orderId,userId,productId,amount);

        repository.save(order);

        publisher.publishOrderCreated(order);

        return orderId;
    }
}
