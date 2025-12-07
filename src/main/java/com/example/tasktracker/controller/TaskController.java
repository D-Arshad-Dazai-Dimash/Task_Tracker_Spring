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

    @PostMapping
    public Task add(@RequestParam String description) {
        return taskService.add(description);
    }
}
