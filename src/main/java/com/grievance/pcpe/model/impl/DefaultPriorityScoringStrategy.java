package com.grievance.pcpe.model.impl;

import com.grievance.pcpe.entity.AreaProfile;
import com.grievance.pcpe.entity.Complaint;
import com.grievance.pcpe.entity.CompliantStats;
import com.grievance.pcpe.enums.PriorityLevel;
import com.grievance.pcpe.model.PriorityScoreResult;
import com.grievance.pcpe.model.PriorityScoringStrategy;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Component
public class DefaultPriorityScoringStrategy implements PriorityScoringStrategy {


    @Override
    public PriorityScoreResult calculate(Complaint complaint, AreaProfile areaProfile, CompliantStats compliantStats) {
        int score = 0;
        StringBuilder reason = new StringBuilder();
        int severityScore = (complaint.getSeverity().getValue() * 40) / 5;
        score +=severityScore;
        reason.append("Severity Contributed ").append(severityScore).append(".");

        // Repeat complaints (20)
        int repeatScore = Math.min(compliantStats.getRepeatCount() * 5, 20);
        score += repeatScore;
        reason.append("Repeat count contributed ")
                .append(repeatScore).append(". ");

        // Area risk (20)
        int areaScore = areaProfile.getRiskLevel().getScore();
        score += areaScore;
        reason.append("Area risk contributed ")
                .append(areaScore).append(". ");

        // Time pending (15)
        long daysPending = ChronoUnit.DAYS.between(
                complaint.getCreatedAt(),
                LocalDateTime.now());

        int timeScore = (int) Math.min(daysPending * 2, 15);
        score += timeScore;
        reason.append("Time pending contributed ")
                .append(timeScore).append(". ");

        // 5. Manual escalation (5)
        if (complaint.isManuallyEscalated()) {
            score += 5;
            reason.append("Manual escalation added 5. ");
        }

        PriorityLevel level = mapToPriorityLevel(score);

        return new PriorityScoreResult(score, level, reason.toString());
    }

    private PriorityLevel mapToPriorityLevel(int score) {
        if (score >= 80) return PriorityLevel.CRITICAL;
        if (score >= 60) return PriorityLevel.HIGH;
        if (score >= 40) return PriorityLevel.MEDIUM;
        return PriorityLevel.LOW;
    }
}
