package com.taskmanager.service;

import com.taskmanager.model.Project;
import com.taskmanager.model.ProjectStatus;
import com.taskmanager.model.Task;
import com.taskmanager.model.Status;
import com.taskmanager.repository.ProjectRepository;
import com.taskmanager.repository.TaskRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class ProjectService {
    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;

    public ProjectService(ProjectRepository projectRepository, TaskRepository taskRepository) {
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
    }

    public Project createProject(String name, String description, LocalDateTime startDate, LocalDateTime targetEndDate) {
        Project project = new Project(name, description, startDate, targetEndDate);
        projectRepository.save(project);
        return project;
    }

    public void addTaskToProject(String projectId, String taskId) {
        Optional<Project> projectOpt = projectRepository.findById(projectId);
        if (projectOpt.isPresent()) {
            Project project = projectOpt.get();
            project.addTask(taskId);
        }
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public List<Project> getActiveProjects() {
        return projectRepository.findActiveProjects();
    }

    public double calculateProjectCompletion(String projectId) {
        Optional<Project> projectOpt = projectRepository.findById(projectId);
        if (projectOpt.isEmpty()) {
            return 0.0;
        }

        Project project = projectOpt.get();
        List<String> taskIds = project.getTaskIds();
        
        if (taskIds.isEmpty()) {
            return 0.0;
        }

        long completedTasks = taskIds.stream()
                .map(taskRepository::findById)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .filter(task -> task.getStatus() == Status.COMPLETED)
                .count();

        return (double) completedTasks / taskIds.size() * 100.0;
    }

    public void completeProject(String projectId) {
        Optional<Project> projectOpt = projectRepository.findById(projectId);
        if (projectOpt.isPresent()) {
            Project project = projectOpt.get();
            project.setStatus(ProjectStatus.COMPLETED);
        }
    }
}
