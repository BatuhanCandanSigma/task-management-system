package com.taskmanager;

import com.taskmanager.model.*;
import com.taskmanager.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class TaskRepositoryTest {
    
    private TaskRepository taskRepository;
    private Task sampleTask;
    
    @BeforeEach
    void setUp() {
        taskRepository = new TaskRepository();
        sampleTask = new Task(
            "Test Task",
            "Test Description",
            Priority.HIGH,
            "testuser",
            LocalDateTime.now().plusDays(5),
            8
        );
    }
    
    @Test
    void testSaveAndFindById() {
        taskRepository.save(sampleTask);
        
        Optional<Task> found = taskRepository.findById(sampleTask.getId());
        
        assertTrue(found.isPresent());
        assertEquals(sampleTask.getId(), found.get().getId());
        assertEquals("Test Task", found.get().getTitle());
    }
    
    @Test
    void testFindByStatus() {
        Task task1 = new Task("Task 1", "Desc 1", Priority.LOW, "user1", LocalDateTime.now().plusDays(1), 4);
        Task task2 = new Task("Task 2", "Desc 2", Priority.MEDIUM, "user2", LocalDateTime.now().plusDays(2), 6);
        
        task1.complete();
        
        taskRepository.save(task1);
        taskRepository.save(task2);
        
        List<Task> completedTasks = taskRepository.findByStatus(Status.COMPLETED);
        List<Task> pendingTasks = taskRepository.findByStatus(Status.PENDING);
        
        assertEquals(1, completedTasks.size());
        assertEquals(1, pendingTasks.size());
        assertEquals("Task 1", completedTasks.get(0).getTitle());
    }
    
    @Test
    void testFindByAssignee() {
        Task task1 = new Task("Task 1", "Desc 1", Priority.LOW, "alice", LocalDateTime.now().plusDays(1), 4);
        Task task2 = new Task("Task 2", "Desc 2", Priority.MEDIUM, "bob", LocalDateTime.now().plusDays(2), 6);
        Task task3 = new Task("Task 3", "Desc 3", Priority.HIGH, "alice", LocalDateTime.now().plusDays(3), 8);
        
        taskRepository.save(task1);
        taskRepository.save(task2);
        taskRepository.save(task3);
        
        List<Task> aliceTasks = taskRepository.findByAssignee("alice");
        
        assertEquals(2, aliceTasks.size());
        assertTrue(aliceTasks.stream().allMatch(t -> t.getAssignedTo().equals("alice")));
    }
    
    @Test
    void testFindOverdueTasks() {
        Task overdueTask = new Task("Overdue", "Desc", Priority.CRITICAL, "user", LocalDateTime.now().minusDays(1), 4);
        Task futureTask = new Task("Future", "Desc", Priority.LOW, "user", LocalDateTime.now().plusDays(5), 4);
        
        taskRepository.save(overdueTask);
        taskRepository.save(futureTask);
        
        List<Task> overdueTasks = taskRepository.findOverdueTasks();
        
        assertEquals(1, overdueTasks.size());
        assertEquals("Overdue", overdueTasks.get(0).getTitle());
        assertTrue(overdueTasks.get(0).isOverdue());
    }
    
    @Test
    void testDelete() {
        taskRepository.save(sampleTask);
        assertEquals(1, taskRepository.count());
        
        taskRepository.delete(sampleTask.getId());
        assertEquals(0, taskRepository.count());
    }
}
