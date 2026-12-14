package com.sarees.catalog.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "designs")
@Data                  // Lombok: auto-generates getters, setters, toString, equals/hashCode
@NoArgsConstructor      // Lombok: empty constructor (JPA requires this)
@AllArgsConstructor     // Lombok: constructor with every field
public class Design {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // DB auto-increments this
    private Long id;

    @Column(unique = true, nullable = false)
    private String designCode;      // e.g. "SLK-2026-014"

    @Column(nullable = false)
    private String name;            // e.g. "Kanjivaram Peacock Blue"

    private String patternType;     // e.g. "Kanjivaram", "Banarasi"

    private String machineSettingRef; // reference code your machine operator uses

    @Column(nullable = false)
    private BigDecimal costPerPiece;    // what it costs YOU to make it

    @Column(nullable = false)
    private BigDecimal retailPrice;

    @Column(nullable = false)
    private BigDecimal wholesalePrice;

    private boolean isActive = true;   // soft-disable a design without deleting history

    private LocalDateTime createdAt = LocalDateTime.now();
}
