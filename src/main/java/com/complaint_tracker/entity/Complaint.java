package com.complaint_tracker.entity;

import com.complaint_tracker.enums.ComplaintStatus;
import com.complaint_tracker.enums.Priority;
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
@Table(name="complaints")
public class Complaint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String title;

    @Column(nullable=false , length=1000)
    private String description;

    @Column(nullable=false , updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime assignedAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private Priority priority;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private ComplaintStatus status;

    //--> relationship
    @ManyToOne
    @JoinColumn(nullable=false ,name="user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name="agent_id")
    private Agent assignedAgent;


}
