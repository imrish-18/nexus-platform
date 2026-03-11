package com.order.domain.model;

import lombok.Getter;

@Getter
public class Order {

    private String orderId;
    private String userId;
    private String productId;
    private double amount;
    private OrderStatus status;

    public Order(String orderId,
                 String userId,
                 String productId,
                 double amount) {

        this.orderId = orderId;
        this.userId = userId;
        this.productId = productId;
        this.amount = amount;
        this.status = OrderStatus.CREATED;
    }

    public void markPaymentCompleted(){
        this.status = OrderStatus.PAYMENT_COMPLETED;
    }

    public void markCancelled(){
        this.status = OrderStatus.CANCELLED;
    }
    public void markInventoryReserved() {
        this.status = OrderStatus.COMPLETED;
    }
}
