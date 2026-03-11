package com.nexus.inventory.model;

import lombok.Getter;

@Getter
public class Inventory {

    private String inventoryId;
    private String productId;
    private int quantity;
    private InventoryStatus status;

    public Inventory(String inventoryId,
                     String productId,
                     int quantity){

        this.inventoryId = inventoryId;
        this.productId = productId;
        this.quantity = quantity;
        this.status = InventoryStatus.PENDING;
    }

    public void markReserved(){
        this.status = InventoryStatus.RESERVED;
    }

    public void markFailed(){
        this.status = InventoryStatus.FAILED;
    }
}
