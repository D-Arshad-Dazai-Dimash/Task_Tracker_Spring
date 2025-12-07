package com.example.tasktracker.service;

import com.example.tasktracker.model.StatusOfProgress;
import com.example.tasktracker.model.Task;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class TaskService {
    private final List<Task> tasks = new ArrayList<>();
    private int counter = 0;

    public List<Task> findAll() {
        return tasks;
    }

    public Task add(String description) {
        Task task = new Task();
        task.setId(++counter);
        task.setDescription(description);
        task.setCreatedAt(LocalDateTime.now());
        task.setUpdatedAt(LocalDateTime.now());
        task.setStatus(StatusOfProgress.TODO);
        tasks.add(task);
        return task;
    }

    public List<Task> findByStatus(StatusOfProgress status){
        List<Task> result = new ArrayList<>();
        for (Task task: tasks){
            if(task.getStatus() == status){
                result.add(task);
            }
        }
        return result;
    }
}
