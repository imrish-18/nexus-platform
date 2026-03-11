package com.order.application.mapper;

import com.order.adapter.out.persistance.OrderEntity;
import com.order.domain.model.Order;
import com.order.domain.model.OrderStatus;

public class OrderMapper {

    public static OrderEntity toEntity(Order order){

        OrderEntity entity = new OrderEntity();

        entity.setId(order.getOrderId());
        entity.setUserId(order.getUserId());
        entity.setProductId(order.getProductId());
        entity.setAmount(order.getAmount());
        entity.setStatus(order.getStatus().name());

        return entity;
    }

    public static Order toDomain(OrderEntity entity){

        Order order = new Order(
                entity.getId(),
                entity.getUserId(),
                entity.getProductId(),
                entity.getAmount()
        );

        order.markPaymentCompleted();

        if(entity.getStatus().equals(OrderStatus.CANCELLED.name())){
            order.markCancelled();
        }

        return order;
    }
}
