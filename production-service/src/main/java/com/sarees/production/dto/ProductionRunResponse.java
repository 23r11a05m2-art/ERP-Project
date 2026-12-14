package com.sarees.production.dto;

import com.sarees.production.entity.ProductionRun;
import com.sarees.production.entity.ProductionStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductionRunResponse {
    private Long id;
    private Long workerId;
    private String workerName;   // convenient to include since we already have the Worker loaded
    private Long designId;
    private Integer quantityProduced;
    private LocalDate productionDate;
    private ProductionStatus status;

    public static ProductionRunResponse fromEntity(ProductionRun run) {
        return new ProductionRunResponse(
                run.getId(),
                run.getWorker().getId(),
                run.getWorker().getName(),
                run.getDesignId(),
                run.getQuantityProduced(),
                run.getProductionDate(),
                run.getStatus()
        );
    }
}
