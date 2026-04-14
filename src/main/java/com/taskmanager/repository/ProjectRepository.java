package com.taskmanager.repository;

import com.taskmanager.model.Project;
import com.taskmanager.model.ProjectStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ProjectRepository {
    private final List<Project> projects;

    public ProjectRepository() {
        this.projects = new ArrayList<>();
    }

    public void save(Project project) {
        projects.add(project);
    }

    public Optional<Project> findById(String id) {
        return projects.stream()
                .filter(project -> project.getId().equals(id))
                .findFirst();
    }

    public List<Project> findAll() {
        return new ArrayList<>(projects);
    }

    public List<Project> findByStatus(ProjectStatus status) {
        return projects.stream()
                .filter(project -> project.getStatus() == status)
                .collect(Collectors.toList());
    }

    public List<Project> findActiveProjects() {
        return findByStatus(ProjectStatus.ACTIVE);
    }

    public int count() {
        return projects.size();
    }
}
