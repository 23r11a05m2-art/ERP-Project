package com.sarees.production.dto;

import com.sarees.production.entity.Worker;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WorkerResponse {
    private Long id;
    private String name;
    private String contact;
    private BigDecimal ratePerPiece;
    private LocalDate joinedDate;
    private boolean isActive;

    public static WorkerResponse fromEntity(Worker w) {
        return new WorkerResponse(
                w.getId(), w.getName(), w.getContact(),
                w.getRatePerPiece(), w.getJoinedDate(), w.isActive());
    }
}
