package com.example.tasktracker.model;

import java.time.LocalDateTime;

public class Task {
    static int counter = 0;
    private int id;
    private String description;
    private StatusOfProgress status; // TODO, IN-PROGRESS, DONE
    private LocalDateTime createdAt; // ISO
    private LocalDateTime updatedAt;

    public Task() {
        counter++;
        this.id = counter;
        this.status = StatusOfProgress.TODO;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    Task(String description, StatusOfProgress status) {
        counter++;
        this.id = counter;
        this.description = description;
        this.status = status;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public StatusOfProgress getStatus() {
        return status;
    }

    public void setStatus(StatusOfProgress status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }


    @Override
    public String toString() {
        return "Task{\n" +
                "  \"id\": " + getId() + ",\n" +
                "  \"description\": \"" + getDescription() + "\",\n" +
                "  \"status\": \"" + getStatus() + "\",\n" +
                "  \"createdAt\": \"" + getCreatedAt() + "\",\n" +
                "  \"updatedAt\": \"" + getUpdatedAt() + "\"\n" +
                "}";
    }
}