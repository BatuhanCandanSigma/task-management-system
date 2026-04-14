package com.taskmanager.service;

import com.taskmanager.model.User;
import com.taskmanager.repository.UserRepository;

import java.util.List;
import java.util.Optional;

public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(String username, String email, String fullName, int maxConcurrentTasks) {
        if (userRepository.exists(username)) {
            throw new IllegalArgumentException("User already exists: " + username);
        }

        User user = new User(username, email, fullName, maxConcurrentTasks);
        userRepository.save(user);
        return user;
    }

    public void addSkillToUser(String username, String skill) {
        Optional<User> userOpt = userRepository.findByUsername(username);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            user.addSkill(skill);
        }
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public List<User> getUsersBySkill(String skill) {
        return userRepository.findBySkill(skill);
    }
}
