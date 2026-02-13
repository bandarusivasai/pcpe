package com.grievance.pcpe.service;

import com.grievance.pcpe.entity.AreaProfile;
import com.grievance.pcpe.entity.Complaint;
import com.grievance.pcpe.entity.CompliantStats;
import com.grievance.pcpe.entity.PriorityHistory;
import com.grievance.pcpe.model.PriorityScoreResult;
import com.grievance.pcpe.model.PriorityScoringStrategy;
import com.grievance.pcpe.repository.PriorityHistoryRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class ComplaintPriorityService {

    @Autowired
    private PriorityScoringEngine priorityScoringEngine;

    @Autowired
    private PriorityHistoryRepository historyRepository;

    @Autowired
    private ApplicationEventPublisher publisher;

    @Transactional
    public void recalculatePriority(Complaint complaint,
                                    AreaProfile areaProfile,
                                    CompliantStats stats) {

        int oldScore = complaint.getPriorityScore();

        PriorityScoreResult result =
                priorityScoringEngine.evaluate(complaint, areaProfile, stats);

        complaint.updatePriority(
                result.getScore(),
                result.getLevel()
        );

        PriorityHistory history = new PriorityHistory();
        history.setComplaintId(complaint.getId());
        history.setOldScore(oldScore);
        history.setNewScore(result.getScore());
        history.setReason(result.getExplanation());

        historyRepository.save(history);
    }


}
