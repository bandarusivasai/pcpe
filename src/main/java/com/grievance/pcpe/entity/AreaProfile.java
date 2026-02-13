package com.grievance.pcpe.entity;

import com.grievance.pcpe.enums.AreaRiskLevel;
import jakarta.persistence.*;

@Entity
@Table(name = "AreaProfile")
public class AreaProfile {

    @Id
    private String areaCode;

    @Enumerated(EnumType.STRING)
    private AreaRiskLevel riskLevel;

    private int populationDensity;

    private boolean sensitiveZone;

    protected AreaProfile() {}

    public String getAreaCode() {
        return areaCode;
    }

    public void setAreaCode(String areaCode) {
        this.areaCode = areaCode;
    }

    public AreaRiskLevel getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(AreaRiskLevel riskLevel) {
        this.riskLevel = riskLevel;
    }

    public int getPopulationDensity() {
        return populationDensity;
    }

    public void setPopulationDensity(int populationDensity) {
        this.populationDensity = populationDensity;
    }

    public boolean isSensitiveZone() {
        return sensitiveZone;
    }

    public void setSensitiveZone(boolean sensitiveZone) {
        this.sensitiveZone = sensitiveZone;
    }
}
