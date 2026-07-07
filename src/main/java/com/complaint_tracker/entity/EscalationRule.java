package com.complaint_tracker.entity;

import com.complaint_tracker.enums.Priority;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name="escalation_rule")

public class EscalationRule {
    //Defining the rules for escalation
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private int slaHours;

    @Enumerated(EnumType.STRING)
    @Column(unique = true,nullable=false)
    private Priority priority;


}
