package com.nexus.inventory.service;

public interface ReserveInventoryUseCase {

    void reserveInventory(String orderId,
                          String productId);
}
