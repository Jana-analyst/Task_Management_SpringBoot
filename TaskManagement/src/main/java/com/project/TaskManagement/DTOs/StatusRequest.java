package com.project.TaskManagement.DTOs;

import lombok.Data;

@Data
public class StatusRequest {
    private Long userId;
    private String status;
}

