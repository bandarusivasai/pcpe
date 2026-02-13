package com.grievance.pcpe.model;

import com.grievance.pcpe.enums.ComplaintCategory;
import com.grievance.pcpe.enums.SeverityLevel;
import jakarta.annotation.Nonnull;


public class ComplaintRequest {

    @Nonnull
    private ComplaintCategory category;

    @Nonnull
    private SeverityLevel severity;

    private String areaCode;

    private String description;

    @Nonnull
    public ComplaintCategory getCategory() {
        return category;
    }

    public void setCategory(@Nonnull ComplaintCategory category) {
        this.category = category;
    }

    @Nonnull
    public SeverityLevel getSeverity() {
        return severity;
    }

    public void setSeverity(@Nonnull SeverityLevel severity) {
        this.severity = severity;
    }

    public String getAreaCode() {
        return areaCode;
    }

    public void setAreaCode(String areaCode) {
        this.areaCode = areaCode;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
