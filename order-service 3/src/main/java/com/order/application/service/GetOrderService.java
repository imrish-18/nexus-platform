package com.order.application.service;

import com.order.domain.model.Order;
import com.order.domain.port.in.GetOrderUseCase;
import com.order.domain.port.out.OrderRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetOrderService
        implements GetOrderUseCase {

    private final OrderRepositoryPort repository;

    @Override
    public Order getOrder(String orderId) {

        return repository.findById(orderId);
    }
}
