package com.complaint_tracker.repository;

import com.complaint_tracker.entity.EscalationRule;
import com.complaint_tracker.enums.Priority;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EscalationRuleRepository extends JpaRepository<EscalationRule, Long> {
    Optional<EscalationRule> findByPriority(Priority priority);
}
