package com.grievance.pcpe.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "ComplaintStats")
public class CompliantStats {

    @Id
    private Long complaintId;

    private int repeatCount;

    private LocalDateTime lastReportedAt;

    protected CompliantStats() {}

    public Long getComplaintId() {
        return complaintId;
    }

    public void setComplaintId(Long complaintId) {
        this.complaintId = complaintId;
    }

    public int getRepeatCount() {
        return repeatCount;
    }

    public void setRepeatCount(int repeatCount) {
        this.repeatCount = repeatCount;
    }

    public LocalDateTime getLastReportedAt() {
        return lastReportedAt;
    }

    public void setLastReportedAt(LocalDateTime lastReportedAt) {
        this.lastReportedAt = lastReportedAt;
    }

    public void incrementRepeat() {
        this.repeatCount++;
        this.lastReportedAt = LocalDateTime.now();
    }
}
