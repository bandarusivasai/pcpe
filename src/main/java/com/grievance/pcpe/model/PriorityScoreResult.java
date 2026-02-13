package com.grievance.pcpe.model;

import com.grievance.pcpe.enums.PriorityLevel;

public class PriorityScoreResult {

    private final int score;
    private final PriorityLevel level;
    private final String explanation;

    public PriorityScoreResult(int score,
                               PriorityLevel level,
                               String explanation) {
        this.score = score;
        this.level = level;
        this.explanation = explanation;
    }

    public int getScore() {
        return score;
    }

    public PriorityLevel getLevel() {
        return level;
    }

    public String getExplanation() {
        return explanation;
    }
}
