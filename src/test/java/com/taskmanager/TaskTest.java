package com.taskmanager;

import com.taskmanager.model.Task;
import com.taskmanager.model.Priority;
import com.taskmanager.model.Status;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class TaskTest {
    
    @Test
    void testTaskCreation() {
        Task task = new Task(
            "Test Task",
            "Test Description",
            Priority.HIGH,
            "testuser",
            LocalDateTime.now().plusDays(5),
            8
        );
        
        assertNotNull(task.getId());
        assertEquals("Test Task", task.getTitle());
        assertEquals(Priority.HIGH, task.getPriority());
        assertEquals(Status.PENDING, task.getStatus());
        assertEquals("testuser", task.getAssignedTo());
    }
    
    @Test
    void testTaskStatusTransitions() {
        Task task = new Task("Task", "Desc", Priority.MEDIUM, "user", LocalDateTime.now().plusDays(1), 4);
        
        assertEquals(Status.PENDING, task.getStatus());
        
        task.start();
        assertEquals(Status.IN_PROGRESS, task.getStatus());
        
        task.complete();
        assertEquals(Status.COMPLETED, task.getStatus());
        assertNotNull(task.getCompletedAt());
    }
    
    @Test
    void testBlockTask() {
        Task task = new Task("Task", "Desc", Priority.MEDIUM, "user", LocalDateTime.now().plusDays(1), 4);
        
        task.block();
        assertEquals(Status.BLOCKED, task.getStatus());
    }
    
    @Test
    void testIsOverdue() {
        Task overdueTask = new Task("Task", "Desc", Priority.LOW, "user", LocalDateTime.now().minusDays(1), 4);
        Task futureTask = new Task("Task", "Desc", Priority.LOW, "user", LocalDateTime.now().plusDays(5), 4);
        
        assertTrue(overdueTask.isOverdue());
        assertFalse(futureTask.isOverdue());
    }
    
    @Test
    void testCompletedTaskNotOverdue() {
        Task task = new Task("Task", "Desc", Priority.LOW, "user", LocalDateTime.now().minusDays(1), 4);
        task.complete();
        
        assertFalse(task.isOverdue());
    }
}
