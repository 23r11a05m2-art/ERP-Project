package com.sarees.production.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class WorkerRequest {

    @NotBlank(message = "name is required")
    private String name;

    private String contact;

    @NotNull(message = "ratePerPiece is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "ratePerPiece must be greater than 0")
    private BigDecimal ratePerPiece;
}
