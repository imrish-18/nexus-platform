package com.order.domain.port.out;

import com.order.domain.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepositoryPort {

    void save(Order order);

    Order findById(String orderId);
}
