package com.complaint_tracker.repository;

import com.complaint_tracker.entity.Complaint;
import com.complaint_tracker.entity.EscalationLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EscalationLogRepository extends JpaRepository<EscalationLog, Long> {
    List<EscalationLog> findByComplaint(Complaint complaint);
}
