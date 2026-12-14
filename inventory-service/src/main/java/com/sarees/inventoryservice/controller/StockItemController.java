package com.sarees.inventoryservice.controller;

import com.sarees.inventoryservice.Dto.StockRequest;
import com.sarees.inventoryservice.Dto.StockResponse;
import com.sarees.inventoryservice.entity.StockItem;
import com.sarees.inventoryservice.Service.StockItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/stock")
@RequiredArgsConstructor
public class StockItemController {

    private final StockItemService stockItemService;

    @GetMapping("/{designId}")
    public ResponseEntity<StockResponse> getStock(@PathVariable Long designId) {
        return ResponseEntity.ok(toResponse(stockItemService.getStock(designId)));
    }

    @PostMapping("/{designId}/add")
    public ResponseEntity<StockResponse> addStock(@PathVariable Long designId,
                                                  @Valid @RequestBody StockRequest request) {
        return ResponseEntity.ok(toResponse(stockItemService.addStock(designId, request.getQuantity())));
    }

    @PostMapping("/{designId}/reduce")
    public ResponseEntity<StockResponse> reduceStock(@PathVariable Long designId,
                                                     @Valid @RequestBody StockRequest request) {
        return ResponseEntity.ok(toResponse(stockItemService.reduceStock(designId, request.getQuantity())));
    }

    // Entity -> DTO, so the API never exposes the entity directly
    private StockResponse toResponse(StockItem item) {
        return new StockResponse(item.getDesignId(), item.getQuantityAvailable(), item.getLastUpdated());
    }
}