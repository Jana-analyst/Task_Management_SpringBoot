package com.project.TaskManagement.Service;

import com.project.TaskManagement.DTOs.*;
import com.project.TaskManagement.Enums.ActivityType;
import com.project.TaskManagement.Enums.TaskPriority;
import com.project.TaskManagement.Enums.TaskStatus;
import com.project.TaskManagement.Models.*;
import com.project.TaskManagement.Repository.ActivityEventRepository;
import com.project.TaskManagement.Repository.CommentRepository;

import com.project.TaskManagement.Repository.TaskRepository;
import com.project.TaskManagement.Repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private UserRepository userRepository;
    private TaskRepository taskRepository;
    private CommentRepository commentRepository;
    private ActivityEventRepository activityEventRepository;

    TaskService(UserRepository userRepository, TaskRepository taskRepository,
                CommentRepository commentRepository,
                ActivityEventRepository activityEventRepository){
        this.userRepository = userRepository;
        this.taskRepository = taskRepository;
        this.commentRepository = commentRepository;
        this.activityEventRepository = activityEventRepository;
    }

    @Transactional
   public void logActivity(Long taskId, ActivityType activityType,
                             String details, User performedBy) {
        ActivityEvent event = ActivityEvent.builder()
                .taskId(taskId)
                .activityType(activityType)
                .details(details)
                .performedBy(performedBy)
                .build();

        activityEventRepository.save(event);
    }

    @Transactional
    public void createTask(TaskRequest taskGiven){

        Optional<User> user1 = userRepository.findById(taskGiven.getCreatedById());
        User createdBy = user1
                .orElseThrow(()->new RuntimeException("Your ID is wrong"));

        User assignedTo = null;
        if (taskGiven.getAssignedToId() != null) {
            assignedTo = userRepository.findById(taskGiven.getAssignedToId())
                    .orElseThrow(() -> new RuntimeException("There is no user with that ID"));
        }

        Task task = new Task();
        task.setTitle(taskGiven.getTitle());
        task.setDescription(taskGiven.getDescription());
        task.setCreatedBy(createdBy);
        task.setAssignedTo(assignedTo);
        task.setDueDate(taskGiven.getDueDate());

        Task savedTask = taskRepository.save(task);
        logActivity(
                savedTask.getId(),
                ActivityType.TASK_CREATED,
                "Task created: ",
                createdBy);
    }

    public Task getTask(Long Id){

        Task task = taskRepository.findById(Id)
                .orElseThrow(()-> new RuntimeException("No Task with that id"));

        return task;
    }

    @Transactional
    public void addCommnet(Long id, CommentRequest commentRequest){
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        User user = userRepository.findById(commentRequest.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Comment comment = new Comment();
        comment.setTask(task);
        comment.setUser(user);
        comment.setText(commentRequest.getText());
        comment.setTimestamp(Instant.now());

        commentRepository.save(comment);

        task.setUpdatedAt(Instant.now());
        taskRepository.save(task);

        logActivity(
                task.getId(),
                ActivityType.COMMENT_ADDED,
                "Comment added by ",
                user);
    }

    @Transactional
    public Task assignee(Long taskId, AssigneeRequest assigneeRequest) {
        System.out.println(">>> ASSIGNEE SERVICE METHOD CALLED <<<");
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found with id"));

        User assignee = userRepository.findById(assigneeRequest.getAssigneeId())
                .orElseThrow(() -> new RuntimeException("User not found with id "));

        User changedBy = userRepository.findById(assigneeRequest.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        task.setAssignedTo(assignee);
        task.setUpdatedAt(Instant.now());

        Task savedTask = taskRepository.save(task);
        logActivity(savedTask.getId(), ActivityType.ASSIGNEE_CHANGED, "Assignee changed", changedBy);

        return savedTask;
    }

    public void taskPrioritye(Long taskId, PriorityRequest priorityRequest) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found with id"));

        User user = userRepository.findById(priorityRequest.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String priorityString = priorityRequest.getPriority().toUpperCase();

        TaskPriority priority = TaskPriority.valueOf(priorityString);

        task.setPriority(priority);
        task.setUpdatedAt(Instant.now());
        Task savedTask = taskRepository.save(task);

        logActivity(savedTask.getId(), ActivityType.PRIORITY_CHANGED, "Priority changed from ", user);
    }

    public void taskDueDate(Long taskId, DueDateRequest dueDateRequest) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found with id"));

        LocalDate dueDate = dueDateRequest.getDueDate();

        if (dueDate.isBefore(LocalDate.now())) {
            throw new RuntimeException("Due date cannot be in the past");
        }

        User user = userRepository.findById(dueDateRequest.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        task.setDueDate(dueDate);
        task.setUpdatedAt(Instant.now());

        Task savedTask = taskRepository.save(task);

        logActivity(savedTask.getId(), ActivityType.DUE_DATE_CHANGED,"Due date changed from ", user);
    }


    public void updateStatus(Long taskId, StatusRequest statusRequest) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        User user = userRepository.findById(statusRequest.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String statusString = statusRequest.getStatus().toUpperCase();
        TaskStatus newStatus = TaskStatus.valueOf(statusString);

        task.setStatus(newStatus);
        task.setUpdatedAt(Instant.now());

        Task savedTask = taskRepository.save(task);

        logActivity(savedTask.getId(), ActivityType.STATUS_CHANGED, "Status changed from ", user);
    }


    public List<ActivityEvent> getHistory(Long taskId) {
        taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        return activityEventRepository.findByTaskId(taskId);
    }


    public List<Task> searchByStatus(List<TaskStatus> statuses) {
        return taskRepository.findAll().stream()
                .filter(t -> statuses.contains(t.getStatus()))
                .toList();
    }


    public List<Task> searchByPriority(List<TaskPriority> priorities) {
        return taskRepository.findAll().stream()
                .filter(t -> priorities.contains(t.getPriority()))
                .toList();
    }


    public List<Task> searchByAssignee(Long assigneeId) {
        return taskRepository.findAll().stream()
                .filter(t -> t.getAssignedTo() != null && t.getAssignedTo().getId().equals(assigneeId))
                .toList();
    }


    public List<Task> searchByCreator(Long creatorId) {
        return taskRepository.findAll().stream()
                .filter(t -> t.getCreatedBy() != null && t.getCreatedBy().getId().equals(creatorId))
                .toList();
    }


    public List<Task> getOverdueTasks() {
        return taskRepository.findAll().stream()
                .filter(t -> t.getDueDate() != null &&
                        t.getDueDate().isBefore(LocalDate.now()) &&
                        t.getStatus() != TaskStatus.COMPLETED)
                .toList();
    }


    public List<Task> sortByPriority() {
        return taskRepository.findAll().stream()
                .sorted((t1, t2) -> {
                    int p1 = t1.getPriority() == TaskPriority.HIGH ? 3 : (t1.getPriority() == TaskPriority.MEDIUM ? 2 : 1);
                    int p2 = t2.getPriority() == TaskPriority.HIGH ? 3 : (t2.getPriority() == TaskPriority.MEDIUM ? 2 : 1);
                    return Integer.compare(p2, p1);
                })
                .toList();
    }

    public List<Task> sortByDueDate() {
        return taskRepository.findAll().stream()
                .filter(t -> t.getDueDate() != null)
                .sorted((t1, t2) -> t1.getDueDate().compareTo(t2.getDueDate()))
                .toList();
    }


    public List<Task> sortByCreatedDate() {
        return taskRepository.findAll().stream()
                .sorted((t1, t2) -> t2.getCreatedAt().compareTo(t1.getCreatedAt()))
                .toList();
    }

    public List<Task> sortByStatus() {
        return taskRepository.findAll().stream()
                .sorted((t1, t2) -> t1.getStatus().compareTo(t2.getStatus()))
                .toList();
    }



}
