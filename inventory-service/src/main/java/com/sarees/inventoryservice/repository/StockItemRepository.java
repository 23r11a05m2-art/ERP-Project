package com.sarees.inventoryservice.repository;

import com.sarees.inventoryservice.entity.StockItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StockItemRepository extends JpaRepository<StockItem, Long> {
    Optional<StockItem> findByDesignId(Long designId);
}