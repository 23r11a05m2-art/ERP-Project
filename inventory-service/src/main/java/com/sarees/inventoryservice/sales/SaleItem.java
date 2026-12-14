package com.sarees.inventoryservice.sales;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Table(name = "sale_items")
@Data
public class SaleItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long designId;

    @Column(nullable = false)
    private Long quantity;

    @Column(nullable = false)
    private BigDecimal pricePerPiece;
}