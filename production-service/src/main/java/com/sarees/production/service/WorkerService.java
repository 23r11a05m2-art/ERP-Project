package com.sarees.production.service;

import com.sarees.production.dto.WorkerRequest;
import com.sarees.production.dto.WorkerResponse;
import com.sarees.production.entity.Worker;
import com.sarees.production.exception.ResourceNotFoundException;
import com.sarees.production.repository.WorkerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkerService {

    private final WorkerRepository workerRepository;

    public WorkerResponse createWorker(WorkerRequest request) {
        Worker worker = new Worker();
        worker.setName(request.getName());
        worker.setContact(request.getContact());
        worker.setRatePerPiece(request.getRatePerPiece());
        worker.setActive(true);

        return WorkerResponse.fromEntity(workerRepository.save(worker));
    }

    public List<WorkerResponse> getAllWorkers() {
        return workerRepository.findAll().stream()
                .map(WorkerResponse::fromEntity)
                .toList();
    }

    public WorkerResponse getWorkerById(Long id) {
        Worker worker = workerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Worker not found with id: " + id));
        return WorkerResponse.fromEntity(worker);
    }
}
