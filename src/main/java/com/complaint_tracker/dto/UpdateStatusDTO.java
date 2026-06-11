package com.complaint_tracker.dto;

import com.complaint_tracker.enums.ComplaintStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateStatusDTO {
    @NotNull(message = "Status is required")
    private ComplaintStatus status;
}
