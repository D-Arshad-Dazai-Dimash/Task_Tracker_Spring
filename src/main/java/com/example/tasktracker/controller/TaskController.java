package com.example.tasktracker.controller;

import com.example.tasktracker.model.StatusOfProgress;
import com.example.tasktracker.model.Task;
import com.example.tasktracker.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public List<Task> list(@RequestParam(required = false) String status) throws IllegalAccessException {
        if (status == null) {
            return taskService.findAll();
        }
        StatusOfProgress st = switch (status.toLowerCase()) {
            case "todo" -> StatusOfProgress.TODO;
            case "done" -> StatusOfProgress.DONE;
            case "in-progress", "in progress" -> StatusOfProgress.InProgress;
            default -> throw new IllegalAccessException("Unknown status " + status);
        };
        return taskService.findByStatus(st);
    }

    @PutMapping("/{id}")
    public Task update(
            @PathVariable int id,
            @RequestParam String description
    ) {
        Task updated = taskService.update(id, description);
        if (updated == null) {
            throw new RuntimeException("Task with id " + id + " not found");
        }
        return updated;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        boolean deleted = taskService.delete(id);
        if (!deleted) {
            throw new RuntimeException("Task with id " + id + " not found");
        }
    }

    @PatchMapping("/{id}/status")
    public Task changeStatus(
            @PathVariable int id,
            @RequestParam String value
    ) {
        StatusOfProgress newStatus = switch (value.toLowerCase()) {
            case "todo" -> StatusOfProgress.TODO;
            case "done" -> StatusOfProgress.DONE;
            case "in-progress", "in progress" -> StatusOfProgress.InProgress;
            default -> throw new RuntimeException("Unknown status: " + value);
        };

        Task updated = taskService.changeStatus(id, newStatus);
        if (updated == null) throw new RuntimeException("Task with id " + id + " not found");
        return updated;
    }

    @PostMapping
    public Task add(@RequestParam String description) {
        return taskService.add(description);
    }
}
