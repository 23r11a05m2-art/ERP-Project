package com.sarees.production.service;

import com.sarees.production.client.CatalogClient;
import com.sarees.production.dto.ProductionRunRequest;
import com.sarees.production.dto.ProductionRunResponse;
import com.sarees.production.entity.ProductionRun;
import com.sarees.production.entity.ProductionStatus;
import com.sarees.production.entity.Worker;
import com.sarees.production.exception.ResourceNotFoundException;
import com.sarees.production.repository.ProductionRunRepository;
import com.sarees.production.repository.WorkerRepository;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductionRunService {

    private final ProductionRunRepository productionRunRepository;
    private final WorkerRepository workerRepository;
    private final CatalogClient catalogClient;

    public ProductionRunResponse createProductionRun(ProductionRunRequest request) {
        Worker worker = workerRepository.findById(request.getWorkerId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Worker not found with id: " + request.getWorkerId()));

        verifyDesign(request.getDesignId());
        ProductionRun run = new ProductionRun();
        run.setWorker(worker);
        run.setDesignId(request.getDesignId());
        run.setQuantityProduced(request.getQuantityProduced());
        run.setProductionDate(
                request.getProductionDate() != null ? request.getProductionDate() : LocalDate.now());
        run.setStatus(ProductionStatus.COMPLETED);

        ProductionRun saved = productionRunRepository.save(run);
        return ProductionRunResponse.fromEntity(saved);
    }

    private void verifyDesign(Long designId) {
        try {
            catalogClient.checkDesignExists(designId);
        } catch (FeignException.NotFound e) {
            System.out.println(e.getMessage());
            throw new ResourceNotFoundException("Design not found with id: " + designId);
        } catch (FeignException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "Catalog Service is unavailable, try again");
        }
    }

    public List<ProductionRunResponse> getAllProductionRuns() {
        return productionRunRepository.findAll().stream()
                .map(ProductionRunResponse::fromEntity)
                .toList();
    }

    public List<ProductionRunResponse> getRunsForDesign(Long designId) {
        return productionRunRepository.findByDesignId(designId).stream()
                .map(ProductionRunResponse::fromEntity)
                .toList();
    }

    // This is exactly what next week's "worker payment" feature will call:
    // give it a worker + date range, it hands back every run in that window.
    public List<ProductionRunResponse> getRunsForWorkerInRange(
            Long workerId, LocalDate startDate, LocalDate endDate) {
        return productionRunRepository
                .findByWorkerIdAndProductionDateBetween(workerId, startDate, endDate)
                .stream()
                .map(ProductionRunResponse::fromEntity)
                .toList();
    }
}
