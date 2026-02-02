package com.todolist.todolist.application.service;

import com.todolist.todolist.application.port.in.TaskUseCase;
import com.todolist.todolist.application.port.out.TaskRepositoryPort;
import com.todolist.todolist.domain.exception.TaskNotFoundException;
import com.todolist.todolist.domain.exception.ValidationException;
import com.todolist.todolist.domain.model.Task;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Servicio de aplicación (Use Case implementation).
 *
 * - Orquesta el dominio y puertos.
 * - Aquí se aplican reglas/validaciones del negocio.
 * - Depende SOLO de puertos (interfaces), no de adaptadores concretos.
 */
@Service
@Transactional
public class TaskService implements TaskUseCase {

    private final TaskRepositoryPort repository;

    public TaskService(TaskRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public Task create(String title, String description) {
        validateTitle(title);
        Task task = Task.newTask(title.trim(), normalize(description));
        return repository.save(task);
    }

    @Override
    @Transactional(readOnly = true)
    public Task getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Task> list(Optional<Boolean> completed) {
        return completed.map(repository::findByCompleted).orElseGet(repository::findAll);
    }

    @Override
    public Task update(Long id, String title, String description, Boolean completed) {
        Task existing = repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));

        // Si title viene null, mantenemos el actual (update parcial).
        String newTitle = (title == null) ? existing.getTitle() : title;
        validateTitle(newTitle);

        String newDesc = (description == null) ? existing.getDescription() : description;
        existing.updateText(newTitle.trim(), normalize(newDesc));

        if (completed != null) {
            existing.markCompleted(completed);
        }

        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new TaskNotFoundException(id);
        }
        repository.deleteById(id);
    }

    private void validateTitle(String title) {
        if (title == null || title.trim().isBlank()) {
            throw new ValidationException("title is required");
        }
        if (title.trim().length() > 120) {
            throw new ValidationException("title max length is 120");
        }
    }

    private String normalize(String s) {
        if (s == null) return null;
        String trimmed = s.trim();
        return trimmed.isBlank() ? null : trimmed;
    }
}
