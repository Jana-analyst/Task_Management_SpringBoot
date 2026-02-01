package com.project.TaskManagement.DTOs;

import com.project.TaskManagement.Enums.Role;
import lombok.Data;

@Data
public class UserCreate {
    private String name;
    private String email;
    private String role;
    private boolean active;
}
