package com.complaint_tracker.repository;

import com.complaint_tracker.entity.Agent;
import com.complaint_tracker.entity.Complaint;
import com.complaint_tracker.entity.User;
import com.complaint_tracker.enums.ComplaintStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
    List<Complaint> findByUser(User user);

    List<Complaint> findByStatus(ComplaintStatus status);

    List<Complaint> findByAssignedAgentAndStatusNot(Agent agent, ComplaintStatus status);

    List<Complaint> findByStatusNotAndAssignedAtBefore(ComplaintStatus status, LocalDateTime time);
}
