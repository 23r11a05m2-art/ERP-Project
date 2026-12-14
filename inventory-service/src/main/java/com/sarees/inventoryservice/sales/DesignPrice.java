package com.sarees.inventoryservice.sales;

import java.math.BigDecimal;

public record DesignPrice(Long id, BigDecimal retailPrice, BigDecimal wholesalePrice, boolean active) {
}