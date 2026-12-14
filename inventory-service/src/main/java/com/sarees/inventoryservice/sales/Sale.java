package com.sarees.inventoryservice.sales;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "sales")
@Data
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String customerName;

    private String customerPhone;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SaleType saleType;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "sale_id")
    private List<SaleItem> items = new ArrayList<>();

    @Column(nullable = false)
    private BigDecimal totalAmount;

    @Column(nullable = false)
    private BigDecimal amountPaid;

    private LocalDateTime saleDate = LocalDateTime.now();

    private BigDecimal gstRate;
    private BigDecimal taxableAmount;   // price before GST
    private BigDecimal gstAmount;

    public BigDecimal getCgst() {
        return gstAmount.divide(BigDecimal.valueOf(2), 2, RoundingMode.HALF_UP);
    }

    public BigDecimal getSgst() {
        return gstAmount.subtract(getCgst());
    }

    // credit still to be collected
    public BigDecimal getBalance() {
        return totalAmount.subtract(amountPaid);
    }
}