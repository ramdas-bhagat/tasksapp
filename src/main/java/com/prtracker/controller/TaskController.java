package com.prtracker.controller;

import com.prtracker.model.Task;
import com.prtracker.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
public class TaskController {
    
    @Autowired
    private TaskService taskService;
    
    // Dashboard - Main page
    @GetMapping("/")
    public String dashboard(Model model, 
                          @RequestParam(value = "filter", required = false) String filter,
                          @RequestParam(value = "assignee", required = false) String assignee) {
        List<Task> tasks;
        String activeFilter = filter != null ? filter : "all";
        
        if (assignee != null && !assignee.isEmpty()) {
            tasks = taskService.getTasksByAssignee(assignee);
            activeFilter = "assignee";
        } else {
            switch (activeFilter) {
                case "pending":
                    tasks = taskService.getPendingTasks();
                    break;
                case "completed":
                    tasks = taskService.getCompletedTasks();
                    break;
                case "in-progress":
                    tasks = taskService.getInProgressTasks();
                    break;
                case "starred":
                    tasks = taskService.getStarredTasks();
                    break;
                case "overdue":
                    tasks = taskService.getOverdueTasks();
                    break;
                case "today":
                    tasks = taskService.getTasksDueToday();
                    break;
                case "week":
                    tasks = taskService.getTasksDueThisWeek();
                    break;
                case "high-priority":
                    tasks = taskService.getHighPriorityTasks();
                    break;
                case "long-pending":
                    tasks = taskService.getPendingTasksOlderThan(3);
                    break;
                default:
                    tasks = taskService.getAllTasks();
            }
        }
        
        model.addAttribute("tasks", tasks);
        model.addAttribute("activeFilter", activeFilter);
        model.addAttribute("selectedAssignee", assignee);
        model.addAttribute("assignees", taskService.getAllAssignees());
        model.addAttribute("statistics", taskService.getStatistics());
        model.addAttribute("newTask", new Task());
        
        return "dashboard";
    }
    
    // Search tasks
    @GetMapping("/search")
    public String searchTasks(@RequestParam("keyword") String keyword, 
                            @RequestParam(value = "assignee", required = false) String assignee,
                            Model model) {
        List<Task> tasks;
        if (assignee != null && !assignee.isEmpty()) {
            tasks = taskService.searchTasksWithAssignee(keyword, assignee);
        } else {
            tasks = taskService.searchTasks(keyword);
        }
        
        model.addAttribute("tasks", tasks);
        model.addAttribute("activeFilter", "search");
        model.addAttribute("searchKeyword", keyword);
        model.addAttribute("selectedAssignee", assignee);
        model.addAttribute("assignees", taskService.getAllAssignees());
        model.addAttribute("statistics", taskService.getStatistics());
        model.addAttribute("newTask", new Task());
        
        return "dashboard";
    }
    
    // Create new task
    @PostMapping("/tasks")
    public String createTask(@Valid @ModelAttribute("newTask") Task task, 
                           BindingResult result, 
                           RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("error", "Please fix the validation errors.");
            return "redirect:/";
        }
        
        taskService.saveTask(task);
        redirectAttributes.addFlashAttribute("success", "Task created successfully!");
        return "redirect:/";
    }
    
    // Show edit task form
    @GetMapping("/tasks/{id}/edit")
    public String editTaskForm(@PathVariable Long id, Model model) {
        Optional<Task> taskOpt = taskService.getTaskById(id);
        if (taskOpt.isPresent()) {
            model.addAttribute("task", taskOpt.get());
            return "edit-task";
        }
        return "redirect:/";
    }
    
    // Update task
    @PostMapping("/tasks/{id}")
    public String updateTask(@PathVariable Long id, 
                           @Valid @ModelAttribute Task task, 
                           BindingResult result, 
                           RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("error", "Please fix the validation errors.");
            return "redirect:/tasks/" + id + "/edit";
        }
        
        Task updatedTask = taskService.updateTask(id, task);
        if (updatedTask != null) {
            redirectAttributes.addFlashAttribute("success", "Task updated successfully!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Task not found.");
        }
        return "redirect:/";
    }
    
    // Delete task
    @PostMapping("/tasks/{id}/delete")
    public String deleteTask(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            taskService.deleteTask(id);
            redirectAttributes.addFlashAttribute("success", "Task deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error deleting task.");
        }
        return "redirect:/";
    }
    
    // Mark task as completed
    @PostMapping("/tasks/{id}/complete")
    public String completeTask(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Task task = taskService.markAsCompleted(id);
        if (task != null) {
            redirectAttributes.addFlashAttribute("success", "Task marked as completed!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Task not found.");
        }
        return "redirect:/";
    }
    
    // Mark task as in progress
    @PostMapping("/tasks/{id}/progress")
    public String markInProgress(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Task task = taskService.markAsInProgress(id);
        if (task != null) {
            redirectAttributes.addFlashAttribute("success", "Task marked as in progress!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Task not found.");
        }
        return "redirect:/";
    }
    
    // Toggle star
    @PostMapping("/tasks/{id}/star")
    public String toggleStar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Task task = taskService.toggleStar(id);
        if (task != null) {
            String message = task.isStarred() ? "Task starred!" : "Task unstarred!";
            redirectAttributes.addFlashAttribute("success", message);
        } else {
            redirectAttributes.addFlashAttribute("error", "Task not found.");
        }
        return "redirect:/";
    }
    
    // AJAX endpoints for quick actions
    @PostMapping("/api/tasks/{id}/toggle-star")
    @ResponseBody
    public String toggleStarAjax(@PathVariable Long id) {
        Task task = taskService.toggleStar(id);
        return task != null ? "success" : "error";
    }
    
    @PostMapping("/api/tasks/{id}/complete")
    @ResponseBody
    public String completeTaskAjax(@PathVariable Long id) {
        Task task = taskService.markAsCompleted(id);
        return task != null ? "success" : "error";
    }
}
