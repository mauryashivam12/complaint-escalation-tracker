package com.complaint_tracker.service;

import com.complaint_tracker.dto.AgentRequestDTO;
import com.complaint_tracker.dto.AgentResponseDTO;
import com.complaint_tracker.entity.Agent;
import com.complaint_tracker.entity.Department;
import com.complaint_tracker.exception.ResourceNotFoundException;
import com.complaint_tracker.repository.AgentRepository;
import com.complaint_tracker.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgentService {
    private final AgentRepository agentRepository;
    private final DepartmentRepository departmentRepository;

    public AgentResponseDTO createAgent(AgentRequestDTO dto) {
        Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + dto.getDepartmentId()));

        Agent agent = new Agent();
        agent.setName(dto.getName());
        agent.setEmail(dto.getEmail());
        agent.setLevel(dto.getLevel());
        agent.setDepartment(department);

        Agent saved = agentRepository.save(agent);
        return mapToResponse(saved);
    }

    public List<AgentResponseDTO> getAllAgents() {
        return agentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private AgentResponseDTO mapToResponse(Agent agent) {
        AgentResponseDTO response = new AgentResponseDTO();
        response.setId(agent.getId());
        response.setName(agent.getName());
        response.setEmail(agent.getEmail());
        response.setLevel(agent.getLevel());
        response.setDepartmentName(agent.getDepartment().getName());
        return response;
    }
}
