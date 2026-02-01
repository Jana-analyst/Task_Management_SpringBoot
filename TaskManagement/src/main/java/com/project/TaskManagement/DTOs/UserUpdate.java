package com.project.TaskManagement.DTOs;

import lombok.Data;

import java.time.Instant;

@Data
public class UserUpdate {
    private long id;
    private String name;
    private String role;
    private Instant UpdateAt =  Instant.now();
}
