package com.todolist.todolist.adapters.in.web.mapper;

import com.todolist.todolist.adapters.in.web.dto.TaskResponse;
import com.todolist.todolist.domain.model.Task;
import org.mapstruct.Mapper;

/**
 * Mapper para exponer el dominio como DTO de salida.
 */
@Mapper(componentModel = "spring")
public interface TaskWebMapper {
    TaskResponse toResponse(Task task);
}
