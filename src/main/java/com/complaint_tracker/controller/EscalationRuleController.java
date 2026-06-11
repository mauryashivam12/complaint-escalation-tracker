package com.complaint_tracker.controller;

import com.complaint_tracker.dto.EscalationRuleRequestDTO;
import com.complaint_tracker.entity.EscalationRule;
import com.complaint_tracker.service.EscalationRuleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/escalation-rules")
@RequiredArgsConstructor
public class EscalationRuleController {
    private final EscalationRuleService escalationRuleService;

    @PostMapping
    public ResponseEntity<EscalationRule> createRule(@Valid @RequestBody EscalationRuleRequestDTO dto) {
        EscalationRule saved = escalationRuleService.createRule(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public ResponseEntity<List<EscalationRule>> getAllRules() {
        return ResponseEntity.ok(escalationRuleService.getAllRules());
    }
}
