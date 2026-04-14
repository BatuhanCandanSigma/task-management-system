package com.taskmanager.util;

import com.taskmanager.model.Priority;
import com.taskmanager.model.Task;
import com.taskmanager.model.User;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DataGenerator {
    private static final Random random = new Random();
    
    private static final String[] TASK_TITLES = {
        "Implement user authentication",
        "Design database schema",
        "Create REST API endpoints",
        "Write unit tests",
        "Update documentation",
        "Fix critical bug in payment system",
        "Optimize query performance",
        "Integrate third-party API",
        "Refactor legacy code",
        "Deploy to production",
        "Set up CI/CD pipeline",
        "Code review for PR #123",
        "Update dependencies",
        "Implement caching layer",
        "Design user interface mockups"
    };
    
    private static final String[] TASK_DESCRIPTIONS = {
        "High priority task requiring immediate attention",
        "Backend implementation with database integration",
        "Frontend component development",
        "Critical system maintenance",
        "Feature enhancement request",
        "Bug fix and testing",
        "Performance optimization task",
        "Security improvement",
        "Documentation update",
        "Infrastructure work"
    };

    public static List<Task> generateSampleTasks(List<User> users, int count) {
        List<Task> tasks = new ArrayList<>();
        
        for (int i = 0; i < count; i++) {
            String title = TASK_TITLES[random.nextInt(TASK_TITLES.length)];
            String description = TASK_DESCRIPTIONS[random.nextInt(TASK_DESCRIPTIONS.length)];
            Priority priority = Priority.values()[random.nextInt(Priority.values().length)];
            String assignee = users.get(random.nextInt(users.size())).getUsername();
            LocalDateTime dueDate = LocalDateTime.now().plusDays(random.nextInt(30) + 1);
            int estimatedHours = random.nextInt(20) + 1;
            
            Task task = new Task(title, description, priority, assignee, dueDate, estimatedHours);
            
            int statusChoice = random.nextInt(10);
            if (statusChoice < 3) {
                task.complete();
            } else if (statusChoice < 6) {
                task.start();
            } else if (statusChoice == 9) {
                task.block();
            }
            
            tasks.add(task);
        }
        
        return tasks;
    }

    public static List<User> generateSampleUsers() {
        List<User> users = new ArrayList<>();
        
        users.add(createUser("alice", "alice@company.com", "Alice Johnson", 5, List.of("Java", "Spring", "SQL")));
        users.add(createUser("bob", "bob@company.com", "Bob Smith", 4, List.of("Python", "Django", "Docker")));
        users.add(createUser("carol", "carol@company.com", "Carol Williams", 6, List.of("JavaScript", "React", "Node.js")));
        users.add(createUser("dave", "dave@company.com", "Dave Brown", 3, List.of("Java", "Microservices", "Kubernetes")));
        users.add(createUser("eve", "eve@company.com", "Eve Davis", 5, List.of("DevOps", "AWS", "Terraform")));
        
        return users;
    }

    private static User createUser(String username, String email, String fullName, int maxTasks, List<String> skills) {
        User user = new User(username, email, fullName, maxTasks);
        skills.forEach(user::addSkill);
        return user;
    }
}
