package com.complaint_tracker.dto;

import com.complaint_tracker.enums.ComplaintStatus;
import com.complaint_tracker.enums.Priority;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ComplaintResponseDTO {
    private Long id;
    private String title;
    private String description;
    private Priority priority;
    private ComplaintStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime assignedAt;
    private String userName;
    private String assignedAgentName;
}
