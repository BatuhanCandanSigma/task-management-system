package com.taskmanager.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Task {
    private final String id;
    private String title;
    private String description;
    private Priority priority;
    private Status status;
    private String assignedTo;
    private LocalDateTime createdAt;
    private LocalDateTime dueDate;
    private LocalDateTime completedAt;
    private int estimatedHours;

    public Task(String title, String description, Priority priority, String assignedTo, LocalDateTime dueDate, int estimatedHours) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = Status.PENDING;
        this.assignedTo = assignedTo;
        this.createdAt = LocalDateTime.now();
        this.dueDate = dueDate;
        this.estimatedHours = estimatedHours;
    }

    public void complete() {
        this.status = Status.COMPLETED;
        this.completedAt = LocalDateTime.now();
    }

    public void start() {
        if (this.status == Status.PENDING) {
            this.status = Status.IN_PROGRESS;
        }
    }

    public void block() {
        this.status = Status.BLOCKED;
    }

    public boolean isOverdue() {
        return dueDate != null && LocalDateTime.now().isAfter(dueDate) && status != Status.COMPLETED;
    }

    public long getDaysUntilDue() {
        if (dueDate == null) return Long.MAX_VALUE;
        return java.time.temporal.ChronoUnit.DAYS.between(LocalDateTime.now(), dueDate);
    }

    // Getters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public Priority getPriority() { return priority; }
    public Status getStatus() { return status; }
    public String getAssignedTo() { return assignedTo; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getDueDate() { return dueDate; }
    public LocalDateTime getCompletedAt() { return completedAt; }
    public int getEstimatedHours() { return estimatedHours; }

    // Setters
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setPriority(Priority priority) { this.priority = priority; }
    public void setStatus(Status status) { this.status = status; }
    public void setAssignedTo(String assignedTo) { this.assignedTo = assignedTo; }
    public void setDueDate(LocalDateTime dueDate) { this.dueDate = dueDate; }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s (Assigned to: %s, Priority: %s, Status: %s)", 
            id.substring(0, 8), title, description, assignedTo, priority, status);
    }
}
