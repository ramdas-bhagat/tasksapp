package com.prtracker.service;

import com.prtracker.model.Task;
import com.prtracker.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    
    @Autowired
    private TaskRepository taskRepository;
    
    // Basic CRUD operations
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }
    
    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }
    
    public Task saveTask(Task task) {
        return taskRepository.save(task);
    }
    
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
    
    // Status-based queries
    public List<Task> getTasksByStatus(Task.Status status) {
        return taskRepository.findByStatusOrderByCreatedAtDesc(status);
    }
    
    public List<Task> getPendingTasks() {
        return getTasksByStatus(Task.Status.PENDING);
    }
    
    public List<Task> getCompletedTasks() {
        return getTasksByStatus(Task.Status.COMPLETED);
    }
    
    public List<Task> getInProgressTasks() {
        return getTasksByStatus(Task.Status.IN_PROGRESS);
    }
    
    // Starred tasks
    public List<Task> getStarredTasks() {
        return taskRepository.findByStarredTrueOrderByCreatedAtDesc();
    }
    
    // Priority-based queries
    public List<Task> getHighPriorityTasks() {
        return taskRepository.findByPriorityOrderByCreatedAtDesc(Task.Priority.HIGH);
    }
    
    // Time-based queries
    public List<Task> getOverdueTasks() {
        return taskRepository.findOverdueTasks(LocalDateTime.now());
    }
    
    public List<Task> getTasksDueToday() {
        return taskRepository.findTasksDueToday(LocalDateTime.now());
    }
    
    public List<Task> getTasksDueThisWeek() {
        LocalDateTime startOfWeek = LocalDateTime.now().with(TemporalAdjusters.previousOrSame(java.time.DayOfWeek.MONDAY));
        LocalDateTime endOfWeek = startOfWeek.plusDays(6);
        return taskRepository.findTasksDueThisWeek(startOfWeek, endOfWeek);
    }
    
    public List<Task> getPendingTasksOlderThan(int days) {
        LocalDateTime cutoffDate = LocalDateTime.now().minusDays(days);
        return taskRepository.findPendingTasksOlderThan(cutoffDate);
    }
    
    // Search functionality
    public List<Task> searchTasks(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllTasks();
        }
        return taskRepository.searchTasks(keyword.trim());
    }
    
    // Task actions
    public Task markAsCompleted(Long id) {
        Optional<Task> taskOpt = getTaskById(id);
        if (taskOpt.isPresent()) {
            Task task = taskOpt.get();
            task.setStatus(Task.Status.COMPLETED);
            task.setCompletedAt(LocalDateTime.now());
            return saveTask(task);
        }
        return null;
    }
    
    public Task markAsInProgress(Long id) {
        Optional<Task> taskOpt = getTaskById(id);
        if (taskOpt.isPresent()) {
            Task task = taskOpt.get();
            task.setStatus(Task.Status.IN_PROGRESS);
            return saveTask(task);
        }
        return null;
    }
    
    public Task toggleStar(Long id) {
        Optional<Task> taskOpt = getTaskById(id);
        if (taskOpt.isPresent()) {
            Task task = taskOpt.get();
            task.setStarred(!task.isStarred());
            return saveTask(task);
        }
        return null;
    }
    
    // Statistics
    public TaskStatistics getStatistics() {
        long totalTasks = taskRepository.count();
        long pendingTasks = taskRepository.countByStatus(Task.Status.PENDING);
        long completedTasks = taskRepository.countByStatus(Task.Status.COMPLETED);
        long inProgressTasks = taskRepository.countByStatus(Task.Status.IN_PROGRESS);
        long overdueTasks = taskRepository.countOverdueTasks(LocalDateTime.now());
        long longPendingTasks = taskRepository.countPendingTasksOlderThan(LocalDateTime.now().minusDays(3));
        
        return new TaskStatistics(totalTasks, pendingTasks, completedTasks, inProgressTasks, overdueTasks, longPendingTasks);
    }
    
    // Task update with validation
    public Task updateTask(Long id, Task updatedTask) {
        Optional<Task> existingTaskOpt = getTaskById(id);
        if (existingTaskOpt.isPresent()) {
            Task existingTask = existingTaskOpt.get();
            existingTask.setTitle(updatedTask.getTitle());
            existingTask.setDescription(updatedTask.getDescription());
            existingTask.setPriority(updatedTask.getPriority());
            existingTask.setStatus(updatedTask.getStatus());
            existingTask.setDueDate(updatedTask.getDueDate());
            existingTask.setEstimatedHours(updatedTask.getEstimatedHours());
            existingTask.setAssignee(updatedTask.getAssignee());
            return saveTask(existingTask);
        }
        return null;
    }
    
    // Assignee-related methods
    public List<Task> getTasksByAssignee(String assignee) {
        return taskRepository.findByAssigneeOrderByCreatedAtDesc(assignee);
    }
    
    public List<String> getAllAssignees() {
        return taskRepository.findDistinctAssignees();
    }
    
    public List<Task> searchTasksWithAssignee(String keyword, String assignee) {
        if (keyword == null || keyword.trim().isEmpty()) {
            if (assignee != null && !assignee.isEmpty()) {
                return getTasksByAssignee(assignee);
            }
            return getAllTasks();
        }
        return taskRepository.searchTasksWithAssignee(keyword.trim(), assignee);
    }
    
    // Statistics class
    public static class TaskStatistics {
        private final long totalTasks;
        private final long pendingTasks;
        private final long completedTasks;
        private final long inProgressTasks;
        private final long overdueTasks;
        private final long longPendingTasks;
        
        public TaskStatistics(long totalTasks, long pendingTasks, long completedTasks, 
                            long inProgressTasks, long overdueTasks, long longPendingTasks) {
            this.totalTasks = totalTasks;
            this.pendingTasks = pendingTasks;
            this.completedTasks = completedTasks;
            this.inProgressTasks = inProgressTasks;
            this.overdueTasks = overdueTasks;
            this.longPendingTasks = longPendingTasks;
        }
        
        public long getTotalTasks() { return totalTasks; }
        public long getPendingTasks() { return pendingTasks; }
        public long getCompletedTasks() { return completedTasks; }
        public long getInProgressTasks() { return inProgressTasks; }
        public long getOverdueTasks() { return overdueTasks; }
        public long getLongPendingTasks() { return longPendingTasks; }
        
        public double getCompletionRate() {
            return totalTasks > 0 ? (double) completedTasks / totalTasks * 100 : 0;
        }
    }
}
