package com.order.domain.port.in;

public interface CreateOrderUseCase {

    String createOrder(String userId,
                       String productId,
                       double amount);
}
