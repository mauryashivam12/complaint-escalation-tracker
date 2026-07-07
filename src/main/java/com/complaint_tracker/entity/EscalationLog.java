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
    // It is log details which get's created everytime when complain get's escalated.
    /* It contains escalation time,
       --> agent name who fail to resolve the complaint,
       --> name of new agent to whom complaint was assigned,
       --> reason why complaint got escalated for eg : SLA breached for high priority
       --> Details/Id of complaint which got escalated.

     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, updatable=false)
    private LocalDateTime escalatedAt;

    @Column(nullable=false)
    private String reason;

    // Relationship--> Which complaint got escalated.(One complaint can b escalated many times)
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

