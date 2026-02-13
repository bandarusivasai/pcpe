package com.grievance.pcpe.contoller;

import com.grievance.pcpe.entity.Complaint;
import com.grievance.pcpe.model.ComplaintRequest;
import com.grievance.pcpe.model.ComplaintResponse;
import com.grievance.pcpe.service.ComplaintPriorityService;
import com.grievance.pcpe.service.ComplaintService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ComplaintController {

    @Autowired
    private ComplaintService service;

    @PostMapping("/fileComplaint")
    public ResponseEntity<ComplaintResponse> createComplaint(@RequestBody ComplaintRequest complaintRequest) {
        Complaint complaint = service.create(complaintRequest);
        return new ResponseEntity<ComplaintResponse>(ComplaintResponse.from(complaint),
                HttpStatus.CREATED);

    }
}
