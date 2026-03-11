package com.nexus.inventory.repository;

import com.nexus.inventory.model.InventoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SpringDataInventoryRepository
        extends JpaRepository<InventoryEntity,String> {

    Optional<InventoryEntity> findByProductId(String productId);
}
