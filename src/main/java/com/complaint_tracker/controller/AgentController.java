package com.complaint_tracker.controller;

import com.complaint_tracker.dto.AgentRequestDTO;
import com.complaint_tracker.dto.AgentResponseDTO;
import com.complaint_tracker.service.AgentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/agents")
@RequiredArgsConstructor
public class AgentController {
    private final AgentService agentService;

    @PostMapping
    public ResponseEntity<AgentResponseDTO> createAgent(@Valid @RequestBody AgentRequestDTO dto) {
        AgentResponseDTO response = agentService.createAgent(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<AgentResponseDTO>> getAllAgents() {
        List<AgentResponseDTO> response = agentService.getAllAgents();
        return ResponseEntity.ok(response);
    }
}
