package com.complaint_tracker.dto;

import com.complaint_tracker.enums.AgentLevel;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AgentRequestDTO {
    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotNull(message = "Level is required")
    private AgentLevel level;

    @NotNull(message = "Department ID is required")
    private Long departmentId;
}
