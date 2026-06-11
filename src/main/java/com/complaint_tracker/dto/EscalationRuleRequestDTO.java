package com.complaint_tracker.dto;


import com.complaint_tracker.enums.Priority;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class EscalationRuleRequestDTO {
    @NotNull(message = "Priority is required")
    private Priority priority;

    @NotNull(message = "SLA hours is required")
    private Integer slaHours;
}
