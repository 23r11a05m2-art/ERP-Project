package com.sarees.production.repository;

import com.sarees.production.entity.Worker;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkerRepository extends JpaRepository<Worker, Long> {
    List<Worker> findByIsActiveTrue();
}
