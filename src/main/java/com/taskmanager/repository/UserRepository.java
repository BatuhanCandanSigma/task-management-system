package com.taskmanager.repository;

import com.taskmanager.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserRepository {
    private final List<User> users;

    public UserRepository() {
        this.users = new ArrayList<>();
    }

    public void save(User user) {
        users.add(user);
    }

    public Optional<User> findByUsername(String username) {
        return users.stream()
                .filter(user -> user.getUsername().equals(username))
                .findFirst();
    }

    public List<User> findAll() {
        return new ArrayList<>(users);
    }

    public List<User> findBySkill(String skill) {
        return users.stream()
                .filter(user -> user.hasSkill(skill))
                .toList();
    }

    public boolean exists(String username) {
        return users.stream()
                .anyMatch(user -> user.getUsername().equals(username));
    }

    public int count() {
        return users.size();
    }
}
