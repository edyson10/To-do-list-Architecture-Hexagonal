package com.todolist.todolist.application.port.in;

import com.todolist.todolist.domain.model.Task;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de entrada: define lo que el sistema "ofrece" al mundo exterior.
 * Controladores/CLI/etc llaman a este puerto.
 */
public interface TaskUseCase {

    Task create(String title, String description);

    Task getById(Long id);

    List<Task> list(Optional<Boolean> completed);

    Task update(Long id, String title, String description, Boolean completed);

    void delete(Long id);
}
