package com.sarees.production.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PayrollResponse {
    private Long workerId;
    private String workerName;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer totalPiecesProduced;
    private BigDecimal ratePerPiece;
    private BigDecimal totalAmountDue;
}
