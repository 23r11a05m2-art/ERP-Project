package com.sarees.inventoryservice.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class StockResponse {
    private Long designId;
    private Long quantityAvailable;
    private LocalDateTime lastUpdated;
}