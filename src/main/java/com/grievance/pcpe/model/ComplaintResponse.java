package com.grievance.pcpe.model;

import com.grievance.pcpe.entity.Complaint;
import com.grievance.pcpe.enums.ComplaintCategory;
import com.grievance.pcpe.enums.PriorityLevel;
import com.grievance.pcpe.enums.SeverityLevel;

import java.time.LocalDateTime;

public class ComplaintResponse {

    private Integer id;
    private ComplaintCategory category;
    private SeverityLevel severity;
    private String pincode;
    private PriorityLevel priorityLevel;
    private int priorityScore;
    private LocalDateTime createdAt;

    public static ComplaintResponse from(Complaint complaint) {
        ComplaintResponse response = new ComplaintResponse();
        response.id = complaint.getId();
        response.category = complaint.getCategory();
        response.severity = complaint.getSeverity();
        response.pincode = complaint.getPincode();
        response.priorityLevel = complaint.getPriorityLevel();
        response.priorityScore = complaint.getPriorityScore();
        response.createdAt = complaint.getCreatedAt();
        return response;
    }
}
