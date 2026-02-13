package com.grievance.pcpe.service;

import com.grievance.pcpe.entity.AreaProfile;
import com.grievance.pcpe.entity.Complaint;
import com.grievance.pcpe.entity.CompliantStats;
import com.grievance.pcpe.model.PriorityScoreResult;
import com.grievance.pcpe.model.PriorityScoringStrategy;
import org.springframework.stereotype.Service;

@Service
public class PriorityScoringEngine {

    private final PriorityScoringStrategy strategy;

    public PriorityScoringEngine(PriorityScoringStrategy strategy) {
        this.strategy = strategy;
    }

    public PriorityScoreResult evaluate(Complaint complaint,
                                        AreaProfile areaProfile,
                                        CompliantStats stats) {
        return strategy.calculate(complaint, areaProfile, stats);
    }
}
