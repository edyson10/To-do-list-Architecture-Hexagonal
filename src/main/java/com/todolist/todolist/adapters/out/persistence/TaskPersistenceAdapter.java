package com.todolist.todolist.adapters.out.persistence;

import com.todolist.todolist.adapters.out.persistence.mapper.TaskPersistenceMapper;
import com.todolist.todolist.application.port.out.TaskRepositoryPort;
import com.todolist.todolist.domain.model.Task;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Adapter OUT: implementa el puerto de persistencia usando JPA/H2.
 *
 * - Aquí sí dependemos de Spring Data, JPA, etc.
 * - El Core (domain + application) no sabe que existe JPA.
 */
@Component
public class TaskPersistenceAdapter implements TaskRepositoryPort {

    private final TaskJpaRepository jpaRepository;
    private final TaskPersistenceMapper mapper;

    public TaskPersistenceAdapter(TaskJpaRepository jpaRepository, TaskPersistenceMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Task save(Task task) {
        TaskJpaEntity entity = mapper.toEntity(task);

        // Importante: si es nuevo, timestamps ya vienen del dominio en Task.newTask()
        // Si es update, el dominio ya actualizó updatedAt.
        TaskJpaEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Task> findById(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Task> findAll() {
        return jpaRepository.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<Task> findByCompleted(boolean completed) {
        return jpaRepository.findByCompleted(completed).stream().map(mapper::toDomain).toList();
    }

    @Override
    public boolean existsById(Long id) {
        return jpaRepository.existsById(id);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
