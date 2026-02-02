package com.todolist.todolist.domain.exception;

/**
 * Validación de negocio (no confundir con @Valid de entrada HTTP).
 */
public class ValidationException extends DomainException {
    public ValidationException(String message) {
        super(message);
    }
}
