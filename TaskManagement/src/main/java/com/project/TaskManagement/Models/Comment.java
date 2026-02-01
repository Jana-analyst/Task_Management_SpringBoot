package com.project.TaskManagement.Models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Builder
@Table(name = "Comments")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "Task", nullable = false)
    private Task task;

    @ManyToOne
    @JoinColumn(name = "Author", nullable = false)
    private User user;

    @Column(nullable = true)
    private String text;

    @Column(nullable = false)
    private Instant timestamp = Instant.now();

}
