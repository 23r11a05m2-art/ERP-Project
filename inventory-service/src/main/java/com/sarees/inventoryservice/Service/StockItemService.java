package com.sarees.inventoryservice.Service;

import com.sarees.inventoryservice.entity.StockItem;
import com.sarees.inventoryservice.exception.InsufficientStockException;
import com.sarees.inventoryservice.exception.ResourceNotFoundException;
import com.sarees.inventoryservice.repository.StockItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class StockItemService {

    private final StockItemRepository stockItemRepository;

    public StockItem getStock(Long designId) {
        return stockItemRepository.findByDesignId(designId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No stock record for design id: " + designId));
    }

    public StockItem addStock(Long designId, Long quantity) {
        StockItem item = stockItemRepository.findByDesignId(designId)
                .orElseGet(() -> {
                    StockItem fresh = new StockItem();
                    fresh.setDesignId(designId);
                    fresh.setQuantityAvailable(0L);
                    return fresh;
                });

        item.setQuantityAvailable(item.getQuantityAvailable() + quantity);
        item.setLastUpdated(LocalDateTime.now());
        return stockItemRepository.save(item);
    }

    public StockItem reduceStock(Long designId, Long quantity) {
        StockItem item = getStock(designId);

        if (item.getQuantityAvailable() < quantity) {
            throw new InsufficientStockException(
                    "Only " + item.getQuantityAvailable() + " in stock for design id: " + designId);
        }

        item.setQuantityAvailable(item.getQuantityAvailable() - quantity);
        item.setLastUpdated(LocalDateTime.now());
        return stockItemRepository.save(item);
    }
}