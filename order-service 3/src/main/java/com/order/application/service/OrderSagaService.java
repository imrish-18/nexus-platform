package com.order.application.service;

import com.order.domain.dto.InventoryReservedEvent;
import com.order.domain.dto.PaymentCompletedEvent;
import com.order.domain.dto.PaymentFailedEvent;
import com.order.domain.model.Order;
import com.order.domain.port.out.OrderRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderSagaService {

    private final OrderRepositoryPort repository;

    public void handlePaymentCompleted(
            PaymentCompletedEvent event){

        Order order =
                repository.findById(event.getOrderId());

        order.markPaymentCompleted();

        repository.save(order);
    }

    public void handlePaymentFailed(
            PaymentFailedEvent event){

        Order order =
                repository.findById(event.getOrderId());

        order.markCancelled();

        repository.save(order);
    }
    public void handleInventoryReserved(
            InventoryReservedEvent event){

        Order order =
                repository.findById(event.getOrderId());

        order.markInventoryReserved();

        repository.save(order);
    }
}
