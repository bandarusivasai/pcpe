package com.grievance.pcpe.service;

import com.grievance.pcpe.entity.Complaint;
import com.grievance.pcpe.model.ComplaintRequest;
import com.grievance.pcpe.model.ComplaintUpdatedEvent;
import com.grievance.pcpe.repository.ComplaintRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComplaintService {

    @Autowired
    private ComplaintRepository complaintRepository;

    @Autowired
    private ApplicationEventPublisher publisher;

    @Transactional
    public Complaint create(ComplaintRequest request) {

        Complaint complaint = new Complaint(
                request.getCategory(),
                request.getSeverity(),
                request.getAreaCode(),
                request.getDescription()
        );

        complaintRepository.save(complaint);

        publisher.publishEvent(
                new ComplaintUpdatedEvent(complaint.getId())
        );

        return complaint;
    }

    public List<Complaint> findAllSortedByPriority() {
        return complaintRepository.findAllByOrderByPriorityScoreDesc();
    }

    @Transactional
    public void escalate(Integer id) {
        Complaint complaint = complaintRepository.findById(id).orElseThrow();
        complaint.escalateManually();

        publisher.publishEvent(new ComplaintUpdatedEvent(id));
    }

    @Transactional
    public void updateStatus(Integer id, String status) {
        Complaint complaint = complaintRepository.findById(id).orElseThrow();
        complaint.setStatus(status);
    }
}
