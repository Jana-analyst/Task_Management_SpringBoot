package com.project.TaskManagement.Models;

import com.project.TaskManagement.Enums.ActivityType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Table(name = "activity_events")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActivityEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "task_id")
    private Long taskId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ActivityType activityType;

    @ManyToOne
    @JoinColumn(name = "performed_by_id", nullable = false)
    private User performedBy;

    @CreationTimestamp
    @Column(nullable = false)
    private Instant timestamp;

    @Column(nullable = false)
    private String details;
}
