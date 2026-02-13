package com.grievance.pcpe.enums;

public enum AreaRiskLevel {

    LOW(5),
    MEDIUM(10),
    HIGH(20);

    private final int score;

    AreaRiskLevel(int score) {
        this.score = score;
    }

    public int getScore() {
        return score;
    }
}
