package com.order.adapter.in.web;

import com.order.domain.model.Order;
import com.order.domain.port.in.CreateOrderUseCase;
import com.order.domain.port.in.GetOrderUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final CreateOrderUseCase createOrder;
    private final GetOrderUseCase getOrder;

    @PostMapping
    public OrderResponse createOrder(
            @RequestHeader("X-User-Id") String userId,
            @RequestBody CreateOrderRequest request){

        String orderId =
                createOrder.createOrder(
                        userId,
                        request.getProductId(),
                        request.getAmount()
                );

        return new OrderResponse(orderId,"CREATED");
    }

    @GetMapping("/{id}")
    public OrderResponse getOrder(@PathVariable String id){

        Order order = getOrder.getOrder(id);

        return new OrderResponse(
                order.getOrderId(),
                order.getStatus().name()
        );
    }
}
