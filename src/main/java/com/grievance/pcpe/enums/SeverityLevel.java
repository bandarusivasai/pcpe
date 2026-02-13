package com.grievance.pcpe.enums;

public enum SeverityLevel {

    LEVEL_1(1),
    LEVEL_2(2),
    LEVEL_3(3),
    LEVEL_4(4),
    LEVEL_5(5);

    private final int value;

    SeverityLevel(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
