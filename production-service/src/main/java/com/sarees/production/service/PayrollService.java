package com.sarees.production.service;

import com.sarees.production.dto.PayrollResponse;
import com.sarees.production.entity.ProductionRun;
import com.sarees.production.entity.Worker;
import com.sarees.production.exception.ResourceNotFoundException;
import com.sarees.production.repository.ProductionRunRepository;
import com.sarees.production.repository.WorkerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PayrollService {

    private final ProductionRunRepository productionRunRepository;
    private final WorkerRepository workerRepository;

    // Uses the exact repository method that was set up in advance for this:
    // findByWorkerIdAndProductionDateBetween
    public PayrollResponse calculatePayroll(Long workerId, LocalDate startDate, LocalDate endDate) {
        Worker worker = workerRepository.findById(workerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Worker not found with id: " + workerId));

        List<ProductionRun> runs = productionRunRepository
                .findByWorkerIdAndProductionDateBetween(workerId, startDate, endDate);

        int totalPieces = runs.stream()
                .mapToInt(ProductionRun::getQuantityProduced)
                .sum();

        BigDecimal totalAmount = worker.getRatePerPiece()
                .multiply(BigDecimal.valueOf(totalPieces));

        return new PayrollResponse(
                worker.getId(),
                worker.getName(),
                startDate,
                endDate,
                totalPieces,
                worker.getRatePerPiece(),
                totalAmount
        );
    }
}
