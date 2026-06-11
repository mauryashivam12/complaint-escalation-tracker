package com.complaint_tracker.service;

import com.complaint_tracker.entity.Agent;
import com.complaint_tracker.entity.Complaint;
import com.complaint_tracker.entity.Department;
import com.complaint_tracker.entity.EscalationLog;
import com.complaint_tracker.enums.AgentLevel;
import com.complaint_tracker.enums.ComplaintStatus;
import com.complaint_tracker.repository.AgentRepository;
import com.complaint_tracker.repository.ComplaintRepository;
import com.complaint_tracker.repository.EscalationLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EscalationService {
    private final ComplaintRepository complaintRepository;
    private final AgentRepository agentRepository;
    private final EscalationLogRepository escalationLogRepository;

    public void escalate(Complaint complaint) {
        Agent currentAgent = complaint.getAssignedAgent();
        AgentLevel currentLevel = currentAgent != null ? currentAgent.getLevel() : null;

        Agent nextAgent = findNextAgent(complaint, currentLevel);

        EscalationLog log = new EscalationLog();
        log.setComplaint(complaint);
        log.setEscalatedFrom(currentAgent);
        log.setEscalatedAt(LocalDateTime.now());

        if (nextAgent == null) {
            log.setEscalatedTo(currentAgent);
            log.setReason("No higher agent available. Complaint stuck at max escalation level.");
            escalationLogRepository.save(log);
            return;
        }

        complaint.setAssignedAgent(nextAgent);
        complaint.setAssignedAt(LocalDateTime.now());

        if (currentLevel == AgentLevel.AGENT) {
            complaint.setStatus(ComplaintStatus.ESCALATED);
            log.setReason("SLA breached. Escalated from AGENT to MANAGER.");
        } else if (currentLevel == AgentLevel.MANAGER) {
            complaint.setStatus(ComplaintStatus.ESCALATED_L2);
            log.setReason("SLA breached again. Escalated from MANAGER to SENIOR_MANAGER.");
        }

        log.setEscalatedTo(nextAgent);
        complaintRepository.save(complaint);
        escalationLogRepository.save(log);
    }

    private Agent findNextAgent(Complaint complaint, AgentLevel currentLevel) {
        Department department = complaint.getAssignedAgent() != null
                ? complaint.getAssignedAgent().getDepartment()
                : null;

        if (department == null) return null;

        if (currentLevel == AgentLevel.AGENT) {
            List<Agent> managers = agentRepository
                    .findByDepartmentAndLevel(department, AgentLevel.MANAGER);
            return managers.isEmpty() ? null : managers.get(0);
        }

        if (currentLevel == AgentLevel.MANAGER) {
            List<Agent> seniors = agentRepository
                    .findByDepartmentAndLevel(department, AgentLevel.SENIOR_MANAGER);
            return seniors.isEmpty() ? null : seniors.get(0);
        }

        return null;
    }
}
