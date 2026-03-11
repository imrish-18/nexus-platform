package com.nexus.inventory.data;

import lombok.Data;

@Data
public class InventoryFailedEvent {

    private String orderId;
}
