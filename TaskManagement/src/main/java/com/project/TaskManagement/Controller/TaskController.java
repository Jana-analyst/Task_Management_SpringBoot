package com.project.TaskManagement.Controller;

import com.project.TaskManagement.DTOs.*;
import com.project.TaskManagement.Enums.TaskPriority;
import com.project.TaskManagement.Enums.TaskStatus;
import com.project.TaskManagement.Models.ActivityEvent;
import com.project.TaskManagement.Models.Task;
import com.project.TaskManagement.Service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    TaskService taskService;

    TaskController(TaskService taskService){
        this.taskService = taskService;
    }

    @PostMapping("/")
    public ResponseEntity<String> createTask(@RequestBody TaskRequest task) {
        taskService.createTask((task));
        return ResponseEntity.ok("user created");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTask(@PathVariable Long id) {
        Task task = taskService.getTask(id);
        return ResponseEntity.ok(task);
    }

    @PatchMapping("/{id}/assignee")
    public ResponseEntity<String> taskAssignee(@PathVariable Long id, @RequestBody AssigneeRequest assigneeRequest){
        taskService.assignee(id,assigneeRequest);
        return ResponseEntity.ok("Task Assinged to User ");
    }

    @PatchMapping("/{id}/priority")
    public ResponseEntity<String> PriorityRequest(@PathVariable Long id, @RequestBody PriorityRequest priorityRequest){
        taskService.taskPrioritye(id, priorityRequest);
        return ResponseEntity.ok("Task Priority Assigned ");
    }
    @PatchMapping("/{id}/status")
    public ResponseEntity<String> StatusRequest(@PathVariable Long id, @RequestBody StatusRequest statusRequest){
        taskService.updateStatus(id, statusRequest);
        return ResponseEntity.ok("Task Priority Assigned ");
    }

    @PatchMapping("/{id}/due-date")
    public ResponseEntity<String> taskDueDate(@PathVariable Long id, @RequestBody DueDateRequest request) {
        taskService.taskDueDate(id, request);
        return ResponseEntity.ok("Task Due Date Assigned");
    }


    @PostMapping("/{id}/comments")
    public ResponseEntity<String> commentGiven(@PathVariable Long id, @RequestBody CommentRequest commentRequest) {
        taskService.addCommnet(id , commentRequest);
        return ResponseEntity.ok("comments assigned");
    }

    @GetMapping("/{id}/history")
    public ResponseEntity<List<ActivityEvent>> getHistory(@PathVariable Long id) {
        List<ActivityEvent> history = taskService.getHistory(id);
        return ResponseEntity.ok(history);
    }

    @GetMapping("/search/status")
    public ResponseEntity<List<Task>> searchByStatus(@RequestParam List<String> status) {
        List<TaskStatus> statuses = status.stream()
                .map(s -> TaskStatus.valueOf(s.toUpperCase()))
                .toList();
        return ResponseEntity.ok(taskService.searchByStatus(statuses));
    }

    @GetMapping("/search/priority")
    public ResponseEntity<List<Task>> searchByPriority(@RequestParam List<String> priority) {
        List<TaskPriority> priorities = priority.stream()
                .map(p -> TaskPriority.valueOf(p.toUpperCase()))
                .toList();
        return ResponseEntity.ok(taskService.searchByPriority(priorities));
    }

    @GetMapping("/search/assignee/{assigneeId}")
    public ResponseEntity<List<Task>> searchByAssignee(@PathVariable Long assigneeId) {
        return ResponseEntity.ok(taskService.searchByAssignee(assigneeId));
    }

    @GetMapping("/search/creator/{creatorId}")
    public ResponseEntity<List<Task>> searchByCreator(@PathVariable Long creatorId) {
        return ResponseEntity.ok(taskService.searchByCreator(creatorId));
    }

    @GetMapping("/search/overdue")
    public ResponseEntity<List<Task>> getOverdueTasks() {
        return ResponseEntity.ok(taskService.getOverdueTasks());
    }


    @GetMapping("/sort/priority")
    public ResponseEntity<List<Task>> sortByPriority() {
        return ResponseEntity.ok(taskService.sortByPriority());
    }

    @GetMapping("/sort/due-date")
    public ResponseEntity<List<Task>> sortByDueDate() {
        return ResponseEntity.ok(taskService.sortByDueDate());
    }

    @GetMapping("/sort/created-date")
    public ResponseEntity<List<Task>> sortByCreatedDate() {
        return ResponseEntity.ok(taskService.sortByCreatedDate());
    }

    @GetMapping("/sort/status")
    public ResponseEntity<List<Task>> sortByStatus() {
        return ResponseEntity.ok(taskService.sortByStatus());
    }



}
