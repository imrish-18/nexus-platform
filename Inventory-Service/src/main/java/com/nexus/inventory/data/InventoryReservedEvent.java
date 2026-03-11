package com.nexus.inventory.data;

import lombok.Data;

@Data
public class InventoryReservedEvent {
    private String orderId;
    private String userId;
    private String email;
}