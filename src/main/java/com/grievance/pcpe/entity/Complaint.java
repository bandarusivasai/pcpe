package com.grievance.pcpe.entity;

import com.grievance.pcpe.enums.ComplaintCategory;
import com.grievance.pcpe.enums.PriorityLevel;
import com.grievance.pcpe.enums.SeverityLevel;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "Complaint")
public class Complaint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Enumerated(EnumType.STRING)
    private ComplaintCategory category;

    @Enumerated(EnumType.STRING)
    private SeverityLevel severity;

    @Enumerated(EnumType.STRING)
    private PriorityLevel priorityLevel;

    @Column(nullable = false)
    private String pincode;

    @Column(length = 500)
    private String description;

    private int priorityScore;

    private boolean manuallyEscalated;

    private LocalDateTime createdAt;

    private LocalDateTime lastUpdatedAt;

    private String status;

    public Complaint(ComplaintCategory category,
                     SeverityLevel severity,
                     String pincode,
                     String description) {

        this.category = category;
        this.severity = severity;
        this.pincode = pincode;
        this.description = description;
        this.createdAt = LocalDateTime.now();
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public ComplaintCategory getCategory() {
        return category;
    }

    public void setCategory(ComplaintCategory category) {
        this.category = category;
    }

    public SeverityLevel getSeverity() {
        return severity;
    }

    public void setSeverity(SeverityLevel severity) {
        this.severity = severity;
    }

    public PriorityLevel getPriorityLevel() {
        return priorityLevel;
    }

    public void setPriorityLevel(PriorityLevel priorityLevel) {
        this.priorityLevel = priorityLevel;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getPriorityScore() {
        return priorityScore;
    }

    public void setPriorityScore(int priorityScore) {
        this.priorityScore = priorityScore;
    }

    public boolean isManuallyEscalated() {
        return manuallyEscalated;
    }

    public void setManuallyEscalated(boolean manuallyEscalated) {
        this.manuallyEscalated = manuallyEscalated;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getLastUpdatedAt() {
        return lastUpdatedAt;
    }

    public void setLastUpdatedAt(LocalDateTime lastUpdatedAt) {
        this.lastUpdatedAt = lastUpdatedAt;
    }

    public void updatePriority(int score, PriorityLevel level) {
        this.priorityScore = score;
        this.priorityLevel = level;
        this.lastUpdatedAt = LocalDateTime.now();
    }

    public void escalateManually() {
        this.manuallyEscalated = true;
    }
}
