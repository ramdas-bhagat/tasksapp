package com.prtracker.repository;

import com.prtracker.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    
    // Find tasks by status
    List<Task> findByStatusOrderByCreatedAtDesc(Task.Status status);
    
    // Find starred tasks
    List<Task> findByStarredTrueOrderByCreatedAtDesc();
    
    // Find overdue tasks
    @Query("SELECT t FROM Task t WHERE t.dueDate < :currentTime AND t.status != 'COMPLETED' ORDER BY t.dueDate ASC")
    List<Task> findOverdueTasks(@Param("currentTime") LocalDateTime currentTime);
    
    // Find pending tasks older than specified days
    @Query("SELECT t FROM Task t WHERE t.status = 'PENDING' AND t.createdAt < :cutoffDate ORDER BY t.createdAt ASC")
    List<Task> findPendingTasksOlderThan(@Param("cutoffDate") LocalDateTime cutoffDate);
    
    // Find tasks by priority
    List<Task> findByPriorityOrderByCreatedAtDesc(Task.Priority priority);
    
    // Find tasks due today
    @Query("SELECT t FROM Task t WHERE DATE(t.dueDate) = DATE(:today) AND t.status != 'COMPLETED' ORDER BY t.dueDate ASC")
    List<Task> findTasksDueToday(@Param("today") LocalDateTime today);
    
    // Find tasks due this week
    @Query("SELECT t FROM Task t WHERE t.dueDate BETWEEN :startOfWeek AND :endOfWeek AND t.status != 'COMPLETED' ORDER BY t.dueDate ASC")
    List<Task> findTasksDueThisWeek(@Param("startOfWeek") LocalDateTime startOfWeek, @Param("endOfWeek") LocalDateTime endOfWeek);
    
    // Search tasks by title or description
    @Query("SELECT t FROM Task t WHERE LOWER(t.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(t.description) LIKE LOWER(CONCAT('%', :keyword, '%')) ORDER BY t.createdAt DESC")
    List<Task> searchTasks(@Param("keyword") String keyword);
    
    // Count tasks by status
    long countByStatus(Task.Status status);
    
    // Count overdue tasks
    @Query("SELECT COUNT(t) FROM Task t WHERE t.dueDate < :currentTime AND t.status != 'COMPLETED'")
    long countOverdueTasks(@Param("currentTime") LocalDateTime currentTime);
    
    // Count pending tasks older than specified days
    @Query("SELECT COUNT(t) FROM Task t WHERE t.status = 'PENDING' AND t.createdAt < :cutoffDate")
    long countPendingTasksOlderThan(@Param("cutoffDate") LocalDateTime cutoffDate);
    
    // Find tasks by assignee
    List<Task> findByAssigneeOrderByCreatedAtDesc(String assignee);
    
    // Find distinct assignees
    @Query("SELECT DISTINCT t.assignee FROM Task t WHERE t.assignee IS NOT NULL ORDER BY t.assignee")
    List<String> findDistinctAssignees();
    
    // Search tasks with assignee filter
    @Query("SELECT t FROM Task t WHERE (LOWER(t.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(t.description) LIKE LOWER(CONCAT('%', :keyword, '%'))) AND (:assignee IS NULL OR t.assignee = :assignee) ORDER BY t.createdAt DESC")
    List<Task> searchTasksWithAssignee(@Param("keyword") String keyword, @Param("assignee") String assignee);
}
