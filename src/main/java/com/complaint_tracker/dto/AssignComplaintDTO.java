package com.complaint_tracker.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AssignComplaintDTO {
    @NotNull(message = "Agent ID is required")
    private Long agentId;
}
