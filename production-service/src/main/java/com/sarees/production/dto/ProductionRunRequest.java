package com.sarees.production.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ProductionRunRequest {

    @NotNull(message = "workerId is required")
    private Long workerId;

    @NotNull(message = "designId is required")
    private Long designId;

    @NotNull(message = "quantityProduced is required")
    @Min(value = 1, message = "quantityProduced must be at least 1")
    private Integer quantityProduced;

    // Optional - defaults to today if not provided (handled in the Service)
    private LocalDate productionDate;
}
