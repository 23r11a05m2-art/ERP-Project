package com.sarees.production.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "production_runs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductionRun {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // WORKER lives in THIS service's own database, so we link to it directly
    // with a real JPA relationship. Spring/Hibernate will manage this as a
    // proper foreign key (worker_id column) and can auto-fetch the Worker
    // details for us when we ask for them.
    @ManyToOne
    @JoinColumn(name = "worker_id", nullable = false)
    private Worker worker;

    // DESIGN lives in Catalog Service - a COMPLETELY DIFFERENT database.
    // We CANNOT use @ManyToOne here; there is no way for this database to
    // join against a table it doesn't have. So we just store the raw ID
    // number. Later, if we need the design's name/price, we make a small
    // HTTP call to Catalog Service asking "tell me about design #14".
    @Column(nullable = false)
    private Long designId;

    @Column(nullable = false)
    private Integer quantityProduced;

    @Column(nullable = false)
    private LocalDate productionDate = LocalDate.now();

    @Enumerated(EnumType.STRING)
    private ProductionStatus status = ProductionStatus.IN_PROGRESS;
}
