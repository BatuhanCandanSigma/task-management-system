package com.taskmanager.util;

import com.taskmanager.model.Task;
import com.taskmanager.model.User;
import com.taskmanager.model.Project;

import java.util.List;

public class DisplayHelper {
    
    public static void displayTasks(List<Task> tasks, String title) {
        ConsoleFormatter.printSubHeader(title);
        
        if (tasks.isEmpty()) {
            System.out.println("  No tasks found.");
            return;
        }
        
        for (Task task : tasks) {
            System.out.printf("  [%s] %s%n", task.getStatus(), task.getTitle());
            System.out.printf("    Priority: %s | Assignee: %s | Est: %dh%n", 
                task.getPriority(), task.getAssignedTo(), task.getEstimatedHours());
            System.out.printf("    Due: %s%n", task.getDueDate());
            
            if (task.isOverdue()) {
                ConsoleFormatter.printWarning("    ⚠ OVERDUE!");
            }
            System.out.println();
        }
    }

    public static void displayUsers(List<User> users) {
        ConsoleFormatter.printSubHeader("Users in System");
        
        for (User user : users) {
            System.out.printf("  %s (@%s)%n", user.getFullName(), user.getUsername());
            System.out.printf("    Email: %s | Max Tasks: %d%n", 
                user.getEmail(), user.getMaxConcurrentTasks());
            System.out.printf("    Skills: %s%n", String.join(", ", user.getSkills()));
            System.out.println();
        }
    }

    public static void displayProjects(List<Project> projects) {
        ConsoleFormatter.printSubHeader("Projects");
        
        if (projects.isEmpty()) {
            System.out.println("  No projects found.");
            return;
        }
        
        for (Project project : projects) {
            System.out.printf("  %s [%s]%n", project.getName(), project.getStatus());
            System.out.printf("    %s%n", project.getDescription());
            System.out.printf("    Tasks: %d | Start: %s%n", 
                project.getTaskIds().size(), project.getStartDate().toLocalDate());
            System.out.println();
        }
    }
}
