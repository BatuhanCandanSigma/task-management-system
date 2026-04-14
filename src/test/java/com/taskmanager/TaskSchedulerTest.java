package com.taskmanager;

import com.taskmanager.service.TaskScheduler;
import com.taskmanager.repository.TaskRepository;
import com.taskmanager.model.Task;
import com.taskmanager.model.Priority;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TaskSchedulerTest {
    
    private TaskScheduler scheduler;
    private TaskRepository taskRepository;
    
    @BeforeEach
    void setUp() {
        taskRepository = new TaskRepository();
        scheduler = new TaskScheduler(taskRepository);
    }
    
    @Test
    void testGetPrioritizedTasks() {
        Task lowPriority = new Task("Low", "Desc", Priority.LOW, "user", LocalDateTime.now().plusDays(5), 4);
        Task highPriority = new Task("High", "Desc", Priority.CRITICAL, "user", LocalDateTime.now().plusDays(5), 4);
        Task mediumPriority = new Task("Medium", "Desc", Priority.MEDIUM, "user", LocalDateTime.now().plusDays(5), 4);
        
        taskRepository.save(lowPriority);
        taskRepository.save(highPriority);
        taskRepository.save(mediumPriority);
        
        List<Task> prioritized = scheduler.getPrioritizedTasks();
        
        assertEquals(3, prioritized.size());
        assertEquals(Priority.CRITICAL, prioritized.get(0).getPriority());
        assertEquals(Priority.MEDIUM, prioritized.get(1).getPriority());
        assertEquals(Priority.LOW, prioritized.get(2).getPriority());
    }
    
    @Test
    void testCalculateWorkload() {
        Task task1 = new Task("Task1", "Desc", Priority.LOW, "alice", LocalDateTime.now().plusDays(1), 5);
        Task task2 = new Task("Task2", "Desc", Priority.MEDIUM, "alice", LocalDateTime.now().plusDays(2), 8);
        Task task3 = new Task("Task3", "Desc", Priority.HIGH, "bob", LocalDateTime.now().plusDays(3), 10);
        
        task2.complete();
        
        taskRepository.save(task1);
        taskRepository.save(task2);
        taskRepository.save(task3);
        
        int aliceWorkload = scheduler.calculateWorkload("alice");
        int bobWorkload = scheduler.calculateWorkload("bob");
        
        assertEquals(5, aliceWorkload);
        assertEquals(10, bobWorkload);
    }
}
