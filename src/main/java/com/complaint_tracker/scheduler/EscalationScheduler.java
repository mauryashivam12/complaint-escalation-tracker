package com.complaint_tracker.scheduler;

import com.complaint_tracker.entity.Complaint;
import com.complaint_tracker.entity.EscalationRule;
import com.complaint_tracker.enums.ComplaintStatus;
import com.complaint_tracker.repository.ComplaintRepository;
import com.complaint_tracker.repository.EscalationRuleRepository;
import com.complaint_tracker.service.EscalationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
@Slf4j
public class EscalationScheduler {
    private final ComplaintRepository complaintRepository;
    private final EscalationRuleRepository escalationRuleRepository;
    private final EscalationService escalationService;


    @Scheduled(fixedRate = 3600000)
    public void checkAndEscalate() {
        log.info("Escalation scheduler running at: {}", LocalDateTime.now());

        List<Complaint> candidates = complaintRepository
                .findByStatusNotAndAssignedAtBefore(
                        ComplaintStatus.RESOLVED,
                        LocalDateTime.now()
                );

        for (Complaint complaint : candidates) {
            Optional<EscalationRule> rule = escalationRuleRepository
                    .findByPriority(complaint.getPriority());

            if (rule.isEmpty()) continue;

            int slaHours = rule.get().getSlaHours();;
            LocalDateTime deadline = complaint.getAssignedAt().plusHours(slaHours);

            if (LocalDateTime.now().isAfter(deadline)) {
                log.info("SLA breached for complaint id: {}", complaint.getId());
                escalationService.escalate(complaint);
            }
        }
    }
}
