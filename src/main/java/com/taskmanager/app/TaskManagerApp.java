package com.taskmanager.app;

import com.taskmanager.model.*;
import com.taskmanager.repository.*;
import com.taskmanager.service.*;
import com.taskmanager.notification.NotificationService;
import com.taskmanager.util.*;

import java.time.LocalDateTime;
import java.util.List;

public class TaskManagerApp {
    
    public static void main(String[] args) {
        ConsoleFormatter.printHeader("TASK MANAGEMENT SYSTEM - DEMO");
        
        TaskRepository taskRepository = new TaskRepository();
        UserRepository userRepository = new UserRepository();
        ProjectRepository projectRepository = new ProjectRepository();
        NotificationService notificationService = new NotificationService();
        
        TaskService taskService = new TaskService(taskRepository, userRepository, notificationService);
        UserService userService = new UserService(userRepository);
        ProjectService projectService = new ProjectService(projectRepository, taskRepository);
        TaskScheduler taskScheduler = new TaskScheduler(taskRepository);
        ReportingService reportingService = new ReportingService(taskRepository, userRepository, projectRepository);
        
        ConsoleFormatter.printInfo("Initializing system with sample data...");
        initializeData(userService, taskService, projectService, userRepository);
        ConsoleFormatter.printSuccess("System initialized successfully!");
        
        displaySystemOverview(reportingService);
        
        displayUserInformation(userService);
        
        displayTasksByStatus(taskService);
        
        displayPrioritizedTasks(taskScheduler);
        
        displayProjectInformation(projectService);
        
        simulateTaskWorkflow(taskService, taskRepository);
        
        displayNotifications(notificationService);
        
        displayUserWorkloads(reportingService, userRepository);
        
        ConsoleFormatter.printHeader("DEMO COMPLETED");
        ConsoleFormatter.printSuccess("Task Management System ran successfully!");
        System.out.println("\nTo run again: mvn exec:java");
    }
    
    private static void initializeData(UserService userService, TaskService taskService, 
                                      ProjectService projectService, UserRepository userRepository) {
        List<User> users = DataGenerator.generateSampleUsers();
        users.forEach(user -> {
            userService.createUser(user.getUsername(), user.getEmail(), 
                                 user.getFullName(), user.getMaxConcurrentTasks());
            user.getSkills().forEach(skill -> 
                userService.addSkillToUser(user.getUsername(), skill));
        });
        
        List<Task> tasks = DataGenerator.generateSampleTasks(users, 25);
        tasks.forEach(taskService.getTaskRepository()::save);
        
        Project project1 = projectService.createProject(
            "E-Commerce Platform",
            "Building a new e-commerce platform with microservices architecture",
            LocalDateTime.now().minusDays(10),
            LocalDateTime.now().plusDays(90)
        );
        
        Project project2 = projectService.createProject(
            "Mobile App Redesign",
            "Complete redesign of the mobile application UI/UX",
            LocalDateTime.now().minusDays(5),
            LocalDateTime.now().plusDays(60)
        );
        
        tasks.stream().limit(15).forEach(task -> 
            projectService.addTaskToProject(project1.getId(), task.getId()));
        
        tasks.stream().skip(15).limit(10).forEach(task -> 
            projectService.addTaskToProject(project2.getId(), task.getId()));
    }
    
    private static void displaySystemOverview(ReportingService reportingService) {
        ConsoleFormatter.printHeader("SYSTEM OVERVIEW");
        System.out.println(reportingService.generateSystemReport());
    }
    
    private static void displayUserInformation(UserService userService) {
        ConsoleFormatter.printHeader("USER DIRECTORY");
        List<User> users = userService.getAllUsers();
        DisplayHelper.displayUsers(users);
    }
    
    private static void displayTasksByStatus(TaskService taskService) {
        ConsoleFormatter.printHeader("TASKS BY STATUS");
        
        List<Task> pendingTasks = taskService.getTasksByStatus(Status.PENDING);
        DisplayHelper.displayTasks(pendingTasks, "Pending Tasks");
        
        List<Task> inProgressTasks = taskService.getTasksByStatus(Status.IN_PROGRESS);
        DisplayHelper.displayTasks(inProgressTasks, "In Progress Tasks");
        
        List<Task> overdueTasks = taskService.getOverdueTasks();
        if (!overdueTasks.isEmpty()) {
            ConsoleFormatter.printWarning("Found " + overdueTasks.size() + " overdue task(s)!");
            DisplayHelper.displayTasks(overdueTasks, "Overdue Tasks");
        }
    }
    
    private static void displayPrioritizedTasks(TaskScheduler taskScheduler) {
        ConsoleFormatter.printHeader("PRIORITIZED TASK QUEUE");
        List<Task> prioritizedTasks = taskScheduler.getPrioritizedTasks();
        DisplayHelper.displayTasks(prioritizedTasks.stream().limit(10).toList(), 
                                  "Top 10 Priority Tasks");
    }
    
    private static void displayProjectInformation(ProjectService projectService) {
        ConsoleFormatter.printHeader("PROJECT STATUS");
        List<Project> projects = projectService.getAllProjects();
        
        for (Project project : projects) {
            double completion = projectService.calculateProjectCompletion(project.getId());
            System.out.printf("%s: %.1f%% complete%n", project.getName(), completion);
        }
        System.out.println();
        
        DisplayHelper.displayProjects(projects);
    }
    
    private static void simulateTaskWorkflow(TaskService taskService, TaskRepository taskRepository) {
        ConsoleFormatter.printHeader("SIMULATING TASK WORKFLOW");
        
        List<Task> pendingTasks = taskService.getTasksByStatus(Status.PENDING);
        if (!pendingTasks.isEmpty()) {
            Task task = pendingTasks.get(0);
            ConsoleFormatter.printInfo("Starting task: " + task.getTitle());
            taskService.startTask(task.getId());
            ConsoleFormatter.printSuccess("Task started successfully!");
        }
        
        List<Task> inProgressTasks = taskService.getTasksByStatus(Status.IN_PROGRESS);
        if (inProgressTasks.size() >= 2) {
            Task task = inProgressTasks.get(0);
            ConsoleFormatter.printInfo("Completing task: " + task.getTitle());
            taskService.completeTask(task.getId());
            ConsoleFormatter.printSuccess("Task completed successfully!");
            
            Task blockedTask = inProgressTasks.get(1);
            ConsoleFormatter.printInfo("Blocking task: " + blockedTask.getTitle());
            taskService.blockTask(blockedTask.getId());
            ConsoleFormatter.printWarning("Task blocked!");
        }
        
        ConsoleFormatter.printInfo("Checking for tasks due soon...");
        taskService.checkAndNotifyDueTasks();
        ConsoleFormatter.printSuccess("Due date check completed!");
    }
    
    private static void displayNotifications(NotificationService notificationService) {
        ConsoleFormatter.printHeader("NOTIFICATIONS");
        
        List<Notification> allNotifications = notificationService.getAllNotifications();
        ConsoleFormatter.printInfo("Total notifications generated: " + allNotifications.size());
        
        if (!allNotifications.isEmpty()) {
            ConsoleFormatter.printSubHeader("Recent Notifications (Last 10)");
            allNotifications.stream()
                .limit(10)
                .forEach(notification -> System.out.println("  " + notification));
        }
    }
    
    private static void displayUserWorkloads(ReportingService reportingService, UserRepository userRepository) {
        ConsoleFormatter.printHeader("USER WORKLOAD ANALYSIS");
        
        List<User> users = userRepository.findAll();
        for (User user : users) {
            ReportingService.UserWorkloadReport report = 
                reportingService.generateUserWorkloadReport(user.getUsername());
            System.out.println("  " + report);
        }
    }
}
