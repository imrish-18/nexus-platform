package com.nexus.inventory.persistance;

import com.nexus.inventory.model.Inventory;
import com.nexus.inventory.model.InventoryEntity;
import com.nexus.inventory.model.ProductEntity;
import com.nexus.inventory.repository.ProductRepository;
import com.nexus.inventory.repository.SpringDataInventoryRepository;
import com.nexus.inventory.service.InventoryRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InventoryPersistenceAdapter
        implements InventoryRepositoryPort {

    private final SpringDataInventoryRepository repository;
    private final ProductRepository productRepository;

    @Override
    public void save(Inventory inventory){

        InventoryEntity entity = new InventoryEntity();

        entity.setInventoryId(inventory.getInventoryId());
        entity.setProductId(inventory.getProductId());
        entity.setQuantity(inventory.getQuantity());
        entity.setStatus(inventory.getStatus().name());

        repository.save(entity);
    }

    @Override
    public boolean isStockAvailable(String productId){

        return true; // simulation
    }

    @Override
    public void reduceStock(String productId){
        ProductEntity product = productRepository
                .findById(productId)
                .orElseThrow(() ->
                        new RuntimeException("Product not found: " + productId)
                );

        if (product.getStock() <= 0) {
            throw new RuntimeException("Stock not available for product: " + productId);
        }

        product.setStock(product.getStock() - 1);

        productRepository.save(product);
    }
}
