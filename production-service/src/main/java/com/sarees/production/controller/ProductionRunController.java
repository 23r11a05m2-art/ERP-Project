package com.sarees.production.controller;

import com.sarees.production.dto.ProductionRunRequest;
import com.sarees.production.dto.ProductionRunResponse;
import com.sarees.production.service.ProductionRunService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/production-runs")
@RequiredArgsConstructor
public class ProductionRunController {

    private final ProductionRunService productionRunService;

    @PostMapping
    public ResponseEntity<ProductionRunResponse> createProductionRun(
            @Valid @RequestBody ProductionRunRequest request) {
        return new ResponseEntity<>(
                productionRunService.createProductionRun(request), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ProductionRunResponse>> getAllProductionRuns() {
        return ResponseEntity.ok(productionRunService.getAllProductionRuns());
    }

    @GetMapping("/by-design/{designId}")
    public ResponseEntity<List<ProductionRunResponse>> getRunsForDesign(@PathVariable Long designId) {
        return ResponseEntity.ok(productionRunService.getRunsForDesign(designId));
    }

    // e.g. GET /api/v1/production-runs/by-worker/3?startDate=2026-08-10&endDate=2026-08-16
    @GetMapping("/by-worker/{workerId}")
    public ResponseEntity<List<ProductionRunResponse>> getRunsForWorkerInRange(
            @PathVariable Long workerId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ResponseEntity.ok(
                productionRunService.getRunsForWorkerInRange(workerId, startDate, endDate));
    }
}
