package com.sarees.production.controller;

import com.sarees.production.dto.PayrollResponse;
import com.sarees.production.service.PayrollService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/payroll")
@RequiredArgsConstructor
public class PayrollController {

    private final PayrollService payrollService;

    // e.g. GET /api/v1/payroll/1?startDate=2026-09-20&endDate=2026-09-27
    @GetMapping("/{workerId}")
    public ResponseEntity<PayrollResponse> getPayroll(
            @PathVariable Long workerId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ResponseEntity.ok(payrollService.calculatePayroll(workerId, startDate, endDate));
    }
}
