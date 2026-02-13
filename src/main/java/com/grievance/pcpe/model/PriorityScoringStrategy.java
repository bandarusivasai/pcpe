package com.grievance.pcpe.model;

import com.grievance.pcpe.entity.AreaProfile;
import com.grievance.pcpe.entity.Complaint;
import com.grievance.pcpe.entity.CompliantStats;

public interface PriorityScoringStrategy {

    PriorityScoreResult calculate(Complaint complaint, AreaProfile areaProfile,
                                  CompliantStats compliantStats);
}
