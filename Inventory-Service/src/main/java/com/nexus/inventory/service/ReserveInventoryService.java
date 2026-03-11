package com.nexus.inventory.service;

import com.nexus.inventory.model.Inventory;
import com.nexus.inventory.persistance.InventoryEventPublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ReserveInventoryService
        implements ReserveInventoryUseCase {

    private final InventoryRepositoryPort repository;
    private final InventoryEventPublisher publisher;

    @Override
    public void reserveInventory(String orderId,
                                 String productId){

        boolean stockAvailable =
                repository.isStockAvailable(productId);

        if(stockAvailable){

            repository.reduceStock(productId);

            Inventory inventory =
                    new Inventory(
                            UUID.randomUUID().toString(),
                            productId,
                            1
                    );

            inventory.markReserved();

            repository.save(inventory);

            publisher.publishInventoryReserved(orderId);

        } else {

            publisher.publishInventoryFailed(orderId);
        }
    }
}
