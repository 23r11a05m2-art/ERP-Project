package com.sarees.production.repository;

import com.sarees.production.entity.ProductionRun;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ProductionRunRepository extends JpaRepository<ProductionRun, Long> {

    List<ProductionRun> findByDesignId(Long designId);

    // This is the query weekly payroll will lean on later:
    // "give me every production run by this worker, in this date range"
    // -> SELECT * FROM production_runs WHERE worker_id = ? AND production_date BETWEEN ? AND ?
    List<ProductionRun> findByWorkerIdAndProductionDateBetween(
            Long workerId, LocalDate startDate, LocalDate endDate);
}
