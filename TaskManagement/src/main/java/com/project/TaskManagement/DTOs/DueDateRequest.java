package com.project.TaskManagement.DTOs;

import lombok.Data;

import java.time.LocalDate;

@Data
public class DueDateRequest {
    private Long userId;
    private LocalDate dueDate;
}
