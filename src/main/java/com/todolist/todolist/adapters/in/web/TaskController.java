package com.todolist.todolist.adapters.in.web;

import com.todolist.todolist.adapters.in.web.dto.TaskCreateRequest;
import com.todolist.todolist.adapters.in.web.dto.TaskResponse;
import com.todolist.todolist.adapters.in.web.dto.TaskUpdateRequest;
import com.todolist.todolist.adapters.in.web.mapper.TaskWebMapper;
import com.todolist.todolist.application.port.in.TaskUseCase;
import com.todolist.todolist.domain.model.Task;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Adapter IN (REST):
 * - Traduce HTTP <-> casos de uso (puerto de entrada).
 * - No contiene lógica de negocio.
 */
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskUseCase useCase;
    private final TaskWebMapper mapper;

    public TaskController(TaskUseCase useCase, TaskWebMapper mapper) {
        this.useCase = useCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TaskResponse create(@Valid @RequestBody TaskCreateRequest request) {
        Task created = useCase.create(request.getTitle(), request.getDescription());
        return mapper.toResponse(created);
    }

    @GetMapping("/{id}")
    public TaskResponse getById(@PathVariable Long id) {
        return mapper.toResponse(useCase.getById(id));
    }

    /**
     * Lista tareas. Permite filtrar:
     * GET /api/tasks?completed=true
     */
    @GetMapping
    public List<TaskResponse> list(@RequestParam(required = false) Boolean completed) {
        return useCase.list(Optional.ofNullable(completed))
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    /**
     * Update parcial.
     * PUT o PATCH: aquí usamos PUT pero el DTO permite nulls => parcial.
     */
    @PutMapping("/{id}")
    public TaskResponse update(@PathVariable Long id, @Valid @RequestBody TaskUpdateRequest request) {
        Task updated = useCase.update(id, request.getTitle(), request.getDescription(), request.getCompleted());
        return mapper.toResponse(updated);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        useCase.delete(id);
    }
}
