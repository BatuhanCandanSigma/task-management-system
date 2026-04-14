package com.taskmanager.service;

import com.taskmanager.model.*;
import com.taskmanager.repository.TaskRepository;
import com.taskmanager.repository.UserRepository;
import com.taskmanager.notification.NotificationService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class TaskService {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final NotificationService notificationService;

    public TaskService(TaskRepository taskRepository, UserRepository userRepository, NotificationService notificationService) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.notificationService = notificationService;
    }

    public Task createTask(String title, String description, Priority priority, String assignee, LocalDateTime dueDate, int estimatedHours) {
        Optional<User> user = userRepository.findByUsername(assignee);
        if (user.isEmpty()) {
            throw new IllegalArgumentException("User not found: " + assignee);
        }

        Task task = new Task(title, description, priority, assignee, dueDate, estimatedHours);
        taskRepository.save(task);

        notificationService.sendNotification(
            assignee,
            String.format("New task assigned: %s", title),
            NotificationType.TASK_ASSIGNED
        );

        return task;
    }

    public void startTask(String taskId) {
        Optional<Task> taskOpt = taskRepository.findById(taskId);
        if (taskOpt.isPresent()) {
            Task task = taskOpt.get();
            task.start();
        }
    }

    public void completeTask(String taskId) {
        Optional<Task> taskOpt = taskRepository.findById(taskId);
        if (taskOpt.isPresent()) {
            Task task = taskOpt.get();
            task.complete();
            
            notificationService.sendNotification(
                task.getAssignedTo(),
                String.format("Task completed: %s", task.getTitle()),
                NotificationType.TASK_COMPLETED
            );
        }
    }

    public void blockTask(String taskId) {
        Optional<Task> taskOpt = taskRepository.findById(taskId);
        if (taskOpt.isPresent()) {
            Task task = taskOpt.get();
            task.block();
            
            notificationService.sendNotification(
                task.getAssignedTo(),
                String.format("Task blocked: %s", task.getTitle()),
                NotificationType.TASK_BLOCKED
            );
        }
    }

    public List<Task> getTasksByUser(String username) {
        return taskRepository.findByAssignee(username);
    }

    public List<Task> getTasksByStatus(Status status) {
        return taskRepository.findByStatus(status);
    }

    public List<Task> getOverdueTasks() {
        return taskRepository.findOverdueTasks();
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public void checkAndNotifyDueTasks() {
        List<Task> allTasks = taskRepository.findAll();
        
        for (Task task : allTasks) {
            if (task.getStatus() != Status.COMPLETED && task.getDaysUntilDue() <= 2 && task.getDaysUntilDue() >= 0) {
                notificationService.sendNotification(
                    task.getAssignedTo(),
                    String.format("Task due soon: %s (Due: %s)", task.getTitle(), task.getDueDate()),
                    NotificationType.TASK_DUE_SOON
                );
            }
            
            if (task.isOverdue()) {
                notificationService.sendNotification(
                    task.getAssignedTo(),
                    String.format("Task overdue: %s", task.getTitle()),
                    NotificationType.TASK_OVERDUE
                );
            }
        }
    }

    public TaskRepository getTaskRepository() {
        return taskRepository;
    }
}
