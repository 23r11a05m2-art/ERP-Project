package com.sarees.inventoryservice.sales;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.List;

public record SaleRequest(
        @NotBlank String customerName,
        String customerPhone,
        @NotNull SaleType saleType,
        @NotNull @PositiveOrZero BigDecimal amountPaid,
        @NotEmpty List<@Valid Item> items) {

    public record Item(@NotNull Long designId, @NotNull @Positive Long quantity) {
    }
}