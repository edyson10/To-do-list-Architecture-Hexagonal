package com.todolist.todolist.adapters.out.persistence.mapper;

import com.todolist.todolist.adapters.out.persistence.TaskJpaEntity;
import com.todolist.todolist.domain.model.Task;
import org.mapstruct.Mapper;

/**
 * Mapper de infraestructura: Domain <-> JPA Entity
 */
@Mapper(componentModel = "spring")
public interface TaskPersistenceMapper {

    TaskJpaEntity toEntity(Task domain);

    Task toDomain(TaskJpaEntity entity);
}
