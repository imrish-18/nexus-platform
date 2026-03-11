package com.order.adapter.out.persistance;

import com.order.application.mapper.OrderMapper;
import com.order.domain.model.Order;
import com.order.domain.port.out.OrderRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderPersistenceAdapter
        implements OrderRepositoryPort {

    private final SpringDataOrderRepository repository;

    @Override
    public void save(Order order){

        repository.save(
                OrderMapper.toEntity(order)
        );
    }

    @Override
    public Order findById(String orderId){

        OrderEntity entity =
                repository.findById(orderId)
                        .orElseThrow();

        return OrderMapper.toDomain(entity);
    }
}

