package com.project.TaskManagement.DTOs;

import lombok.Data;

@Data
public class AssigneeRequest {
    private Long userId;
    private Long assigneeId;
}
