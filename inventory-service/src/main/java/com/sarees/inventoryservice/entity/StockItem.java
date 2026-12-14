package com.sarees.inventoryservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDateTime;

@Entity
@Table(name="stock_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StockItem {
@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   @Column(nullable=false,unique = true)
   private Long designId;
   @Column(nullable=false)
    private Long quantityAvailable;

   private LocalDateTime lastUpdated =  LocalDateTime.now();
}
