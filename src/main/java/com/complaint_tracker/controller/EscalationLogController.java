package com.complaint_tracker.controller;

import com.complaint_tracker.dto.EscalationLogResponseDTO;
import com.complaint_tracker.service.EscalationLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/escalations")
@RequiredArgsConstructor
public class EscalationLogController {
    private final EscalationLogService escalationLogService;

    @GetMapping("/{complaintId}")
    public ResponseEntity<List<EscalationLogResponseDTO>> getEscalationHistory(
            @PathVariable Long complaintId) {
        List<EscalationLogResponseDTO> response = escalationLogService
                .getEscalationHistory(complaintId);
        return ResponseEntity.ok(response);
    }
}
