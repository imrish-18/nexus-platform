package com.nexus.inventory.data;

import lombok.Data;

@Data
public class PaymentCompletedEvent {

    private String orderId;
    private String productId;
}
