package com.complaint_tracker.service;

import com.complaint_tracker.dto.AssignComplaintDTO;
import com.complaint_tracker.dto.ComplaintRequestDTO;
import com.complaint_tracker.dto.ComplaintResponseDTO;
import com.complaint_tracker.dto.UpdateStatusDTO;
import com.complaint_tracker.entity.Agent;
import com.complaint_tracker.entity.Complaint;
import com.complaint_tracker.entity.User;
import com.complaint_tracker.enums.ComplaintStatus;
import com.complaint_tracker.exception.ResourceNotFoundException;
import com.complaint_tracker.repository.AgentRepository;
import com.complaint_tracker.repository.ComplaintRepository;
import com.complaint_tracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ComplaintService {
    private final ComplaintRepository complaintRepository;
    private final UserRepository userRepository;
    private final AgentRepository agentRepository;

    public ComplaintResponseDTO raiseComplaint(ComplaintRequestDTO dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + dto.getUserId()));

        Complaint complaint = new Complaint();
        complaint.setTitle(dto.getTitle());
        complaint.setDescription(dto.getDescription());
        complaint.setPriority(dto.getPriority());
        complaint.setStatus(ComplaintStatus.OPEN);
        complaint.setCreatedAt(LocalDateTime.now());
        complaint.setUser(user);

        Complaint saved = complaintRepository.save(complaint);
        return mapToResponse(saved);
    }
    public ComplaintResponseDTO getComplaintById(Long id) {
        Complaint complaint = complaintRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Complaint not found with id: " + id));
        return mapToResponse(complaint);
    }
    public ComplaintResponseDTO assignComplaint(Long complaintId, AssignComplaintDTO dto) {
        Complaint complaint = complaintRepository.findById(complaintId)
                .orElseThrow(() -> new ResourceNotFoundException("Complaint not found with id: " + complaintId));

        if (complaint.getStatus() == ComplaintStatus.RESOLVED) {
            throw new RuntimeException("Cannot assign an already resolved complaint");
        }

        Agent agent = agentRepository.findById(dto.getAgentId())
                .orElseThrow(() -> new ResourceNotFoundException("Agent not found with id: " + dto.getAgentId()));

        complaint.setAssignedAgent(agent);
        complaint.setStatus(ComplaintStatus.ASSIGNED);
        complaint.setAssignedAt(LocalDateTime.now());

        Complaint saved = complaintRepository.save(complaint);
        return mapToResponse(saved);
    }
    public ComplaintResponseDTO updateStatus(Long complaintId, UpdateStatusDTO dto) {
        Complaint complaint = complaintRepository.findById(complaintId)
                .orElseThrow(() -> new ResourceNotFoundException("Complaint not found with id: " + complaintId));

        if (complaint.getStatus() == ComplaintStatus.RESOLVED) {
            throw new RuntimeException("Complaint is already resolved");
        }

        if (dto.getStatus() == ComplaintStatus.OPEN) {
            throw new RuntimeException("Cannot manually set status back to OPEN");
        }

        if (dto.getStatus() == ComplaintStatus.ESCALATED ||
                dto.getStatus() == ComplaintStatus.ESCALATED_L2) {
            throw new RuntimeException("Escalation is handled automatically by the system");
        }

        complaint.setStatus(dto.getStatus());
        Complaint saved = complaintRepository.save(complaint);
        return mapToResponse(saved);
    }
    public List<ComplaintResponseDTO> getComplaintsByUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        return complaintRepository.findByUser(user)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<ComplaintResponseDTO> getComplaintsByStatus(ComplaintStatus status) {
        return complaintRepository.findByStatus(status)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    private ComplaintResponseDTO mapToResponse(Complaint complaint) {
        ComplaintResponseDTO response = new ComplaintResponseDTO();
        response.setId(complaint.getId());
        response.setTitle(complaint.getTitle());
        response.setDescription(complaint.getDescription());
        response.setPriority(complaint.getPriority());
        response.setStatus(complaint.getStatus());
        response.setCreatedAt(complaint.getCreatedAt());
        response.setAssignedAt(complaint.getAssignedAt());
        response.setUserName(complaint.getUser().getName());

        if (complaint.getAssignedAgent() != null) {
            response.setAssignedAgentName(complaint.getAssignedAgent().getName());
        }

        return response;
    }
}
