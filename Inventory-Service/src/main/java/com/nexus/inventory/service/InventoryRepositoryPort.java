package com.nexus.inventory.service;

import com.nexus.inventory.model.Inventory;

public interface InventoryRepositoryPort {

    void save(Inventory inventory);

    boolean isStockAvailable(String productId);

    void reduceStock(String productId);
}
