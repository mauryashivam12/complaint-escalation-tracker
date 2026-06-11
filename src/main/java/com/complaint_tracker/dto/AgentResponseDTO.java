package com.complaint_tracker.dto;

import com.complaint_tracker.enums.AgentLevel;
import lombok.Data;

@Data
public class AgentResponseDTO {
    private Long id;
    private String name;
    private String email;
    private AgentLevel level;
    private String departmentName;
}
