package com.sarees.catalog.dto;

import com.sarees.catalog.entity.Design;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

// This is what we SEND BACK to the client.
// Note: costPerPiece is deliberately left OUT — that's your internal cost,
// no reason to expose it to a wholesale buyer hitting this same API later.
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DesignResponse {
    private Long id;
    private String designCode;
    private String name;
    private String patternType;
    private BigDecimal retailPrice;
    private BigDecimal wholesalePrice;
    private boolean isActive;
    private LocalDateTime createdAt;

    // Converts an Entity into this Response shape. Keeps that logic in one place.
    public static DesignResponse fromEntity(Design d) {
        return new DesignResponse(
                d.getId(),
                d.getDesignCode(),
                d.getName(),
                d.getPatternType(),
                d.getRetailPrice(),
                d.getWholesalePrice(),
                d.isActive(),
                d.getCreatedAt()
        );
    }
}
