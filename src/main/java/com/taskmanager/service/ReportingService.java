package com.taskmanager.service;

import com.taskmanager.model.*;
import com.taskmanager.repository.TaskRepository;
import com.taskmanager.repository.UserRepository;
import com.taskmanager.repository.ProjectRepository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ReportingService {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;

    public ReportingService(TaskRepository taskRepository, UserRepository userRepository, ProjectRepository projectRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.projectRepository = projectRepository;
    }

    public TaskStatistics generateTaskStatistics() {
        List<Task> allTasks = taskRepository.findAll();
        
        long totalTasks = allTasks.size();
        long completedTasks = allTasks.stream().filter(t -> t.getStatus() == Status.COMPLETED).count();
        long inProgressTasks = allTasks.stream().filter(t -> t.getStatus() == Status.IN_PROGRESS).count();
        long pendingTasks = allTasks.stream().filter(t -> t.getStatus() == Status.PENDING).count();
        long blockedTasks = allTasks.stream().filter(t -> t.getStatus() == Status.BLOCKED).count();
        long overdueTasks = allTasks.stream().filter(Task::isOverdue).count();

        Map<Priority, Long> tasksByPriority = allTasks.stream()
                .collect(Collectors.groupingBy(Task::getPriority, Collectors.counting()));

        return new TaskStatistics(totalTasks, completedTasks, inProgressTasks, pendingTasks, blockedTasks, overdueTasks, tasksByPriority);
    }

    public UserWorkloadReport generateUserWorkloadReport(String username) {
        List<Task> userTasks = taskRepository.findByAssignee(username);
        
        int totalTasks = userTasks.size();
        int activeTasks = (int) userTasks.stream()
                .filter(t -> t.getStatus() == Status.IN_PROGRESS || t.getStatus() == Status.PENDING)
                .count();
        int completedTasks = (int) userTasks.stream()
                .filter(t -> t.getStatus() == Status.COMPLETED)
                .count();
        int estimatedHours = userTasks.stream()
                .filter(t -> t.getStatus() != Status.COMPLETED && t.getStatus() != Status.CANCELLED)
                .mapToInt(Task::getEstimatedHours)
                .sum();

        return new UserWorkloadReport(username, totalTasks, activeTasks, completedTasks, estimatedHours);
    }

    public String generateSystemReport() {
        StringBuilder report = new StringBuilder();
        
        report.append("=== SYSTEM REPORT ===\n\n");
        
        TaskStatistics stats = generateTaskStatistics();
        report.append("Task Statistics:\n");
        report.append(String.format("  Total Tasks: %d\n", stats.totalTasks()));
        report.append(String.format("  Completed: %d (%.1f%%)\n", stats.completedTasks(), stats.getCompletionRate()));
        report.append(String.format("  In Progress: %d\n", stats.inProgressTasks()));
        report.append(String.format("  Pending: %d\n", stats.pendingTasks()));
        report.append(String.format("  Blocked: %d\n", stats.blockedTasks()));
        report.append(String.format("  Overdue: %d\n", stats.overdueTasks()));
        
        report.append("\nTasks by Priority:\n");
        stats.tasksByPriority().forEach((priority, count) -> 
            report.append(String.format("  %s: %d\n", priority, count))
        );
        
        report.append(String.format("\nTotal Users: %d\n", userRepository.count()));
        report.append(String.format("Total Projects: %d\n", projectRepository.count()));
        
        return report.toString();
    }

    public record TaskStatistics(
        long totalTasks,
        long completedTasks,
        long inProgressTasks,
        long pendingTasks,
        long blockedTasks,
        long overdueTasks,
        Map<Priority, Long> tasksByPriority
    ) {
        public double getCompletionRate() {
            return totalTasks == 0 ? 0.0 : (double) completedTasks / totalTasks * 100.0;
        }
    }

    public record UserWorkloadReport(
        String username,
        int totalTasks,
        int activeTasks,
        int completedTasks,
        int estimatedHours
    ) {
        @Override
        public String toString() {
            return String.format("User: %s | Total: %d | Active: %d | Completed: %d | Est. Hours: %d",
                    username, totalTasks, activeTasks, completedTasks, estimatedHours);
        }
    }
}
