package com.complaint_tracker.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="escalation_log")

public class EscalationLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, updatable=false)
    private LocalDateTime escalatedAt;

    @Column(nullable=false)
    private String reason;

    @ManyToOne
    @JoinColumn(name="complaint_id" , nullable=false)
    private Complaint complaint;

    @ManyToOne
    @JoinColumn(name = "escalated_from_agent_id")
    private Agent escalatedFrom;

    @ManyToOne
    @JoinColumn(name = "escalated_to_agent_id", nullable = false)
    private Agent escalatedTo;


}

