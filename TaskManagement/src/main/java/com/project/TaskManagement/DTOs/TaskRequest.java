package com.project.TaskManagement.DTOs;

import com.project.TaskManagement.Enums.TaskPriority;
import com.project.TaskManagement.Enums.TaskStatus;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TaskRequest {

    private String title;
    private String description;
    private TaskStatus status;
    private TaskPriority priority;
    private Long createdById;
    private Long assignedToId;
    private LocalDate dueDate;
}
