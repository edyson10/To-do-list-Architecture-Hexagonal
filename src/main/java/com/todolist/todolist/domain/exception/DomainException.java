package com.todolist.todolist.domain.exception;

/**
 * Excepción base del dominio.
 * Útil para distinguir errores "del negocio" vs. técnicos.
 */
public class DomainException extends RuntimeException {
    public DomainException(String message) { super(message); }
}
