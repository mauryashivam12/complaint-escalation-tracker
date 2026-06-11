package com.complaint_tracker.repository;

import com.complaint_tracker.entity.Agent;
import com.complaint_tracker.entity.Department;
import com.complaint_tracker.enums.AgentLevel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AgentRepository extends JpaRepository<Agent,Long> {
    // to find agent by department and level
    List<Agent> findByDepartmentAndLevel(Department department , AgentLevel level);
}
