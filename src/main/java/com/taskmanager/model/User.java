package com.taskmanager.model;

import java.util.ArrayList;
import java.util.List;

public class User {
    private final String username;
    private final String email;
    private final String fullName;
    private int maxConcurrentTasks;
    private final List<String> skills;

    public User(String username, String email, String fullName, int maxConcurrentTasks) {
        this.username = username;
        this.email = email;
        this.fullName = fullName;
        this.maxConcurrentTasks = maxConcurrentTasks;
        this.skills = new ArrayList<>();
    }

    public void addSkill(String skill) {
        if (!skills.contains(skill)) {
            skills.add(skill);
        }
    }

    public boolean hasSkill(String skill) {
        return skills.contains(skill);
    }

    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getFullName() { return fullName; }
    public int getMaxConcurrentTasks() { return maxConcurrentTasks; }
    public List<String> getSkills() { return new ArrayList<>(skills); }

    public void setMaxConcurrentTasks(int max) {
        this.maxConcurrentTasks = max;
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - Skills: %s", fullName, username, skills);
    }
}
