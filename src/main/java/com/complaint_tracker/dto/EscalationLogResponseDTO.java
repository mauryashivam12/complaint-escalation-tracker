package com.complaint_tracker.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EscalationLogResponseDTO {
    private Long id;
    private Long complaintId;
    private String escalatedFromAgentName;
    private String escalatedToAgentName;
    private LocalDateTime escalatedAt;
    private String reason;
}
