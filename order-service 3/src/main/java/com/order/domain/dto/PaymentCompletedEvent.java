package com.order.domain.dto;

import lombok.Data;

@Data
public class PaymentCompletedEvent {

    private String orderId;
    private  String productId;
}
