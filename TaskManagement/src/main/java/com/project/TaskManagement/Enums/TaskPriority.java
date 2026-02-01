package com.project.TaskManagement.Enums;

public enum TaskPriority {
    LOW(1),
    MEDIUM(2),
    HIGH(3),
    CRITICAL(4);

    private int score;
    TaskPriority(int score){
        this.score = score;
    }

}
