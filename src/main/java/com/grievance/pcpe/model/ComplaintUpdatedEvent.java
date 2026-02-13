package com.grievance.pcpe.model;

public class ComplaintUpdatedEvent {

    private final Integer complaintId;

    public ComplaintUpdatedEvent(Integer complaintId) {
        this.complaintId = complaintId;
    }

    public Integer getComplaintId() {
        return complaintId;
    }
}
