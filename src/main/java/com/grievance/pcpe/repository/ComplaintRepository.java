package com.grievance.pcpe.repository;

import com.grievance.pcpe.entity.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ComplaintRepository extends JpaRepository<Complaint, Integer> {

    List<Complaint> findAllByOrderByPriorityScoreDesc();

    @Query("select c.id from Complaint c where c.status = 'OPEN'")
    List<Long> findAllOpenComplaintIds();
}
