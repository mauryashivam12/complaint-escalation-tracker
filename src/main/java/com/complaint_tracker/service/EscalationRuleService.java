package com.complaint_tracker.service;

import com.complaint_tracker.dto.EscalationRuleRequestDTO;
import com.complaint_tracker.entity.EscalationRule;
import com.complaint_tracker.repository.EscalationRuleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EscalationRuleService {
    private final EscalationRuleRepository escalationRuleRepository;

    public EscalationRule createRule(EscalationRuleRequestDTO dto) {
        if (escalationRuleRepository.findByPriority(dto.getPriority()).isPresent()) {
            throw new RuntimeException("Rule already exists for priority: " + dto.getPriority());
        }

        EscalationRule rule = new EscalationRule();
        rule.setPriority(dto.getPriority());
        rule.setSlaHours(dto.getSlaHours());

        return escalationRuleRepository.save(rule);
    }

    public List<EscalationRule> getAllRules() {
        return escalationRuleRepository.findAll();
    }

}
