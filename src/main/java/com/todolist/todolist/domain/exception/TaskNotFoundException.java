package com.todolist.todolist.domain.exception;

/** Se lanza cuando una tarea no existe. */
public class TaskNotFoundException extends DomainException {
    public TaskNotFoundException(Long id) {
        super("Task not found with id=" + id);
    }
}
