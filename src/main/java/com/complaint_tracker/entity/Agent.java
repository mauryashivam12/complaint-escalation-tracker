package com.complaint_tracker.entity;

import com.complaint_tracker.enums.AgentLevel;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name="agents")
public class Agent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String name;

    @Column(nullable=false , unique = true)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private AgentLevel level;

    //--> relationships
    @ManyToOne
    @JoinColumn(nullable=false , name="department_id")
    private Department department;

}
