package com.prtracker.config;

import com.prtracker.model.Task;
import com.prtracker.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataLoader implements CommandLineRunner {
    
    @Autowired
    private TaskRepository taskRepository;
    
    @Override
    public void run(String... args) throws Exception {
        if (taskRepository.count() == 0) {
            loadSampleData();
        }
    }
    
    private void loadSampleData() {
        // Sample tasks
        Task task1 = new Task("Complete project documentation", "Write comprehensive documentation for the task manager project");
        task1.setPriority(Task.Priority.HIGH);
        task1.setStatus(Task.Status.IN_PROGRESS);
        task1.setDueDate(LocalDateTime.now().plusDays(2));
        task1.setEstimatedHours(4);
        task1.setStarred(true);
        task1.setAssignee("John Doe");
        
        Task task2 = new Task("Review code changes", "Review the recent pull requests and provide feedback");
        task2.setPriority(Task.Priority.MEDIUM);
        task2.setStatus(Task.Status.PENDING);
        task2.setDueDate(LocalDateTime.now().plusDays(1));
        task2.setEstimatedHours(2);
        task2.setAssignee("Jane Smith");
        
        Task task3 = new Task("Setup CI/CD pipeline", "Configure continuous integration and deployment for the project");
        task3.setPriority(Task.Priority.HIGH);
        task3.setStatus(Task.Status.PENDING);
        task3.setDueDate(LocalDateTime.now().plusDays(5));
        task3.setEstimatedHours(8);
        task3.setStarred(true);
        task3.setAssignee("Mike Johnson");
        
        Task task4 = new Task("Update dependencies", "Update all project dependencies to latest versions");
        task4.setPriority(Task.Priority.LOW);
        task4.setStatus(Task.Status.COMPLETED);
        task4.setDueDate(LocalDateTime.now().minusDays(1));
        task4.setEstimatedHours(1);
        task4.setCompletedAt(LocalDateTime.now().minusHours(2));
        task4.setAssignee("John Doe");
        
        Task task5 = new Task("Prepare presentation", "Create slides for the upcoming team meeting");
        task5.setPriority(Task.Priority.MEDIUM);
        task5.setStatus(Task.Status.PENDING);
        task5.setDueDate(LocalDateTime.now().minusDays(1)); // Overdue
        task5.setEstimatedHours(3);
        task5.setAssignee("Sarah Wilson");
        
        Task task6 = new Task("Database optimization", "Optimize database queries and improve performance");
        task6.setPriority(Task.Priority.HIGH);
        task6.setStatus(Task.Status.PENDING);
        task6.setDueDate(LocalDateTime.now().plusDays(7));
        task6.setEstimatedHours(6);
        task6.setAssignee("Mike Johnson");
        
        Task task7 = new Task("Write unit tests", "Add comprehensive unit tests for all service classes");
        task7.setPriority(Task.Priority.MEDIUM);
        task7.setStatus(Task.Status.IN_PROGRESS);
        task7.setDueDate(LocalDateTime.now().plusDays(3));
        task7.setEstimatedHours(5);
        task7.setAssignee("Jane Smith");
        
        Task task8 = new Task("Research new framework", "Investigate and evaluate new frontend framework options");
        task8.setPriority(Task.Priority.LOW);
        task8.setStatus(Task.Status.PENDING);
        task8.setDueDate(LocalDateTime.now().plusDays(14));
        task8.setEstimatedHours(4);
        task8.setAssignee("Sarah Wilson");
        
        // Create some old pending tasks
        Task oldTask1 = new Task("Old pending task", "This task has been pending for a long time");
        oldTask1.setPriority(Task.Priority.MEDIUM);
        oldTask1.setStatus(Task.Status.PENDING);
        oldTask1.setCreatedAt(LocalDateTime.now().minusDays(5));
        oldTask1.setDueDate(LocalDateTime.now().plusDays(1));
        oldTask1.setAssignee("John Doe");
        
        Task oldTask2 = new Task("Another old task", "Another task that's been pending");
        oldTask2.setPriority(Task.Priority.LOW);
        oldTask2.setStatus(Task.Status.PENDING);
        oldTask2.setCreatedAt(LocalDateTime.now().minusDays(7));
        oldTask2.setDueDate(LocalDateTime.now().plusDays(3));
        oldTask2.setAssignee("Mike Johnson");
        
        // Save all tasks
        taskRepository.save(task1);
        taskRepository.save(task2);
        taskRepository.save(task3);
        taskRepository.save(task4);
        taskRepository.save(task5);
        taskRepository.save(task6);
        taskRepository.save(task7);
        taskRepository.save(task8);
        taskRepository.save(oldTask1);
        taskRepository.save(oldTask2);
        
        System.out.println("Sample data loaded successfully!");
    }
}
