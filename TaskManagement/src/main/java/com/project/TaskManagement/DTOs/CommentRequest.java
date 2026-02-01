package com.project.TaskManagement.DTOs;

import lombok.Data;

@Data
public class CommentRequest {
    private String text;
    private Long userId;
}
