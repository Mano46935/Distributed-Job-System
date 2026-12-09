package org.example.repository;

import org.example.model.OutboxStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.example.model.Outbox;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface OutboxRepository extends JpaRepository<Outbox,Integer> {
List<Outbox> findByStatus(OutboxStatus status);
}
