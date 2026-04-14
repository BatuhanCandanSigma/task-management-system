package com.taskmanager.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Project {
    private final String id;
    private String name;
    private String description;
    private LocalDateTime startDate;
    private LocalDateTime targetEndDate;
    private final List<String> taskIds;
    private ProjectStatus status;

    public Project(String name, String description, LocalDateTime startDate, LocalDateTime targetEndDate) {
        this.id = java.util.UUID.randomUUID().toString();
        this.name = name;
        this.description = description;
        this.startDate = startDate;
        this.targetEndDate = targetEndDate;
        this.taskIds = new ArrayList<>();
        this.status = ProjectStatus.ACTIVE;
    }

    public void addTask(String taskId) {
        if (!taskIds.contains(taskId)) {
            taskIds.add(taskId);
        }
    }

    public void removeTask(String taskId) {
        taskIds.remove(taskId);
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public LocalDateTime getStartDate() { return startDate; }
    public LocalDateTime getTargetEndDate() { return targetEndDate; }
    public List<String> getTaskIds() { return new ArrayList<>(taskIds); }
    public ProjectStatus getStatus() { return status; }

    public void setStatus(ProjectStatus status) { this.status = status; }
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return String.format("Project: %s (%d tasks) - Status: %s", name, taskIds.size(), status);
    }
}
