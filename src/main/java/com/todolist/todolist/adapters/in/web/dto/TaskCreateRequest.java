package com.todolist.todolist.adapters.in.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO de entrada para crear una tarea.
 * Validación a nivel de API (entrada HTTP).
 */
public class TaskCreateRequest {

    @NotBlank(message = "title is required")
    @Size(max = 120, message = "title max length is 120")
    private String title;

    @Size(max = 2000, message = "description max length is 2000")
    private String description;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
