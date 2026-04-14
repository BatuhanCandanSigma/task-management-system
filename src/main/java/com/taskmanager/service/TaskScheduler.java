package com.taskmanager.service;

import com.taskmanager.model.Task;
import com.taskmanager.model.Priority;
import com.taskmanager.model.Status;
import com.taskmanager.repository.TaskRepository;

import java.util.List;
import java.util.Comparator;
import java.util.stream.Collectors;

public class TaskScheduler {
    private final TaskRepository taskRepository;

    public TaskScheduler(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getPrioritizedTasks() {
        return taskRepository.findAll().stream()
                .filter(task -> task.getStatus() != Status.COMPLETED && task.getStatus() != Status.CANCELLED)
                .sorted(Comparator
                        .comparing(Task::getPriority, (p1, p2) -> Integer.compare(p2.getValue(), p1.getValue()))
                        .thenComparing(Task::getDaysUntilDue)
                )
                .collect(Collectors.toList());
    }

    public List<Task> getTasksForUser(String username, int limit) {
        return taskRepository.findByAssignee(username).stream()
                .filter(task -> task.getStatus() == Status.PENDING || task.getStatus() == Status.IN_PROGRESS)
                .sorted(Comparator
                        .comparing(Task::getPriority, (p1, p2) -> Integer.compare(p2.getValue(), p1.getValue()))
                        .thenComparing(Task::getDaysUntilDue)
                )
                .limit(limit)
                .collect(Collectors.toList());
    }

    public Task getNextTaskForUser(String username) {
        List<Task> tasks = getTasksForUser(username, 1);
        return tasks.isEmpty() ? null : tasks.get(0);
    }

    public int calculateWorkload(String username) {
        return taskRepository.findByAssignee(username).stream()
                .filter(task -> task.getStatus() == Status.PENDING || task.getStatus() == Status.IN_PROGRESS)
                .mapToInt(Task::getEstimatedHours)
                .sum();
    }

    public String recommendAssignee(List<String> usernames, TaskRepository taskRepo) {
        return usernames.stream()
                .min(Comparator.comparingInt(username -> 
                    taskRepo.findByAssignee(username).stream()
                            .filter(task -> task.getStatus() != Status.COMPLETED && task.getStatus() != Status.CANCELLED)
                            .mapToInt(Task::getEstimatedHours)
                            .sum()
                ))
                .orElse(usernames.isEmpty() ? null : usernames.get(0));
    }
}
