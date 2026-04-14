package com.taskmanager.repository;

import com.taskmanager.model.Task;
import com.taskmanager.model.Status;
import com.taskmanager.model.Priority;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TaskRepository {
    private final List<Task> tasks;

    public TaskRepository() {
        this.tasks = new ArrayList<>();
    }

    public void save(Task task) {
        tasks.add(task);
    }

    public Optional<Task> findById(String id) {
        return tasks.stream()
                .filter(task -> task.getId().equals(id))
                .findFirst();
    }

    public List<Task> findAll() {
        return new ArrayList<>(tasks);
    }

    public List<Task> findByStatus(Status status) {
        return tasks.stream()
                .filter(task -> task.getStatus() == status)
                .collect(Collectors.toList());
    }

    public List<Task> findByAssignee(String username) {
        return tasks.stream()
                .filter(task -> task.getAssignedTo().equals(username))
                .collect(Collectors.toList());
    }

    public List<Task> findByPriority(Priority priority) {
        return tasks.stream()
                .filter(task -> task.getPriority() == priority)
                .collect(Collectors.toList());
    }

    public List<Task> findOverdueTasks() {
        return tasks.stream()
                .filter(Task::isOverdue)
                .collect(Collectors.toList());
    }

    public void delete(String id) {
        tasks.removeIf(task -> task.getId().equals(id));
    }

    public int count() {
        return tasks.size();
    }
}
