package com.grievance.pcpe.repository;

import com.grievance.pcpe.entity.PriorityHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PriorityHistoryRepository extends JpaRepository<PriorityHistory, Integer> {
}
