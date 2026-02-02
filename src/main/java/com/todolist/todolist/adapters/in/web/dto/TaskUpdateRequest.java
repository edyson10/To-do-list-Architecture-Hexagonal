package com.todolist.todolist.adapters.in.web.dto;

import jakarta.validation.constraints.Size;

/**
 * DTO de entrada para actualizar parcialmente.
 * - Campos null => no se actualizan (PATCH-like).
 */
public class TaskUpdateRequest {

    @Size(max = 120, message = "title max length is 120")
    private String title;

    @Size(max = 2000, message = "description max length is 2000")
    private String description;

    private Boolean completed;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Boolean getCompleted() { return completed; }
    public void setCompleted(Boolean completed) { this.completed = completed; }
}
