package org.example.repository;

import org.example.model.FailedJobs;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeadLetterQueueRepo extends JpaRepository<FailedJobs,Integer> {
}
