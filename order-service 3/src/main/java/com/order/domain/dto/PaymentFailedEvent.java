package com.order.domain.dto;

import lombok.Data;

@Data
public class PaymentFailedEvent {

    private String orderId;
}
