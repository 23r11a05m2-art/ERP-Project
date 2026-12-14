package com.sarees.catalog.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

// This is what the CLIENT sends us when creating/updating a design.
// The @NotBlank / @NotNull / @DecimalMin annotations are enforced automatically
// by Spring BEFORE the request even reaches our Controller method body.
@Data
public class DesignRequest {

    @NotBlank(message = "designCode is required")
    private String designCode;

    @NotBlank(message = "name is required")
    private String name;

    private String patternType;

    private String machineSettingRef;

    @NotNull(message = "costPerPiece is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "costPerPiece must be greater than 0")
    private BigDecimal costPerPiece;

    @NotNull(message = "retailPrice is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "retailPrice must be greater than 0")
    private BigDecimal retailPrice;

    @NotNull(message = "wholesalePrice is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "wholesalePrice must be greater than 0")
    private BigDecimal wholesalePrice;
}
