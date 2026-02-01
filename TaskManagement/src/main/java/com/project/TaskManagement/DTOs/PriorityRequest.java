package com.project.TaskManagement.DTOs;

import lombok.Data;

@Data
public class PriorityRequest {
    private Long userId;
    private String priority;
}
