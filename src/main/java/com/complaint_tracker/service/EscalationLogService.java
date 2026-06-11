package com.complaint_tracker.service;

import com.complaint_tracker.dto.EscalationLogResponseDTO;
import com.complaint_tracker.entity.Complaint;
import com.complaint_tracker.entity.EscalationLog;
import com.complaint_tracker.exception.ResourceNotFoundException;
import com.complaint_tracker.repository.ComplaintRepository;
import com.complaint_tracker.repository.EscalationLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EscalationLogService {
    private final EscalationLogRepository escalationLogRepository;
    private final ComplaintRepository complaintRepository;

    public List<EscalationLogResponseDTO> getEscalationHistory(Long complaintId) {
        Complaint complaint = complaintRepository.findById(complaintId)
                .orElseThrow(() -> new ResourceNotFoundException("Complaint not found with id: " + complaintId));

        return escalationLogRepository.findByComplaint(complaint)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private EscalationLogResponseDTO mapToResponse(EscalationLog log) {
        EscalationLogResponseDTO response = new EscalationLogResponseDTO();
        response.setId(log.getId());
        response.setComplaintId(log.getComplaint().getId());
        response.setEscalatedAt(log.getEscalatedAt());
        response.setReason(log.getReason());

        if (log.getEscalatedFrom() != null) {
            response.setEscalatedFromAgentName(log.getEscalatedFrom().getName());
        }

        response.setEscalatedToAgentName(log.getEscalatedTo().getName());
        return response;
    }
}
