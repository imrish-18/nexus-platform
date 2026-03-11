package com.order.domain.port.in;

import com.order.domain.model.Order;

public interface GetOrderUseCase {

    Order getOrder(String orderId);
}
