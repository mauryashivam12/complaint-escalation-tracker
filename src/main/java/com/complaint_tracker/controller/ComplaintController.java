package com.complaint_tracker.controller;

import com.complaint_tracker.dto.AssignComplaintDTO;
import com.complaint_tracker.dto.ComplaintRequestDTO;
import com.complaint_tracker.dto.ComplaintResponseDTO;
import com.complaint_tracker.dto.UpdateStatusDTO;
import com.complaint_tracker.enums.ComplaintStatus;
import com.complaint_tracker.service.ComplaintService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/complaints")
@RequiredArgsConstructor
public class ComplaintController {
    private final ComplaintService complaintService;

    @PostMapping
    public ResponseEntity<ComplaintResponseDTO> raiseComplaint(@Valid @RequestBody ComplaintRequestDTO dto) {
        ComplaintResponseDTO response = complaintService.raiseComplaint(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ComplaintResponseDTO> getComplaintById(@PathVariable Long id) {
        ComplaintResponseDTO response = complaintService.getComplaintById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/assign")
    public ResponseEntity<ComplaintResponseDTO> assignComplaint(@PathVariable Long id,
                                                                @Valid @RequestBody AssignComplaintDTO dto) {
        ComplaintResponseDTO response = complaintService.assignComplaint(id, dto);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<ComplaintResponseDTO> updateStatus(@PathVariable Long id,
                                                             @Valid @RequestBody UpdateStatusDTO dto) {
        ComplaintResponseDTO response = complaintService.updateStatus(id, dto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ComplaintResponseDTO>> getComplaintsByUser(@PathVariable Long userId) {
        List<ComplaintResponseDTO> response = complaintService.getComplaintsByUser(userId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<ComplaintResponseDTO>> getComplaintsByStatus(@PathVariable ComplaintStatus status) {
        List<ComplaintResponseDTO> response = complaintService.getComplaintsByStatus(status);
        return ResponseEntity.ok(response);
    }
}
