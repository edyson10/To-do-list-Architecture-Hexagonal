package com.todolist.todolist.application.port.out;

import com.todolist.todolist.domain.model.Task;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida: el Core define lo que necesita del exterior (persistencia).
 * La implementación real vive en un "adapter out".
 */
public interface TaskRepositoryPort {

    Task save(Task task);

    Optional<Task> findById(Long id);

    List<Task> findAll();

    List<Task> findByCompleted(boolean completed);

    boolean existsById(Long id);

    void deleteById(Long id);
}
