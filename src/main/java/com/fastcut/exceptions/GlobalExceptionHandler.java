package com.fastcut.exceptions;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private Map<String, Object> buildErrorBody(HttpStatus status, String message, String path) {
        Map<String, Object> body = new HashMap<>();
        body.put("status", status.value());
        body.put("error", status.getReasonPhrase());
        body.put("message", message);
        body.put("path", path);
        return body;
    }

    @ExceptionHandler(BusinessRuleException.class)
    public ResponseEntity<Map<String, Object>> handleBusinessRule(BusinessRuleException ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        return ResponseEntity.status(status).body(buildErrorBody(status, ex.getMessage(), request.getRequestURI()));
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleNotFound(ResourceNotFoundException ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        return ResponseEntity.status(status).body(buildErrorBody(status, ex.getMessage(), request.getRequestURI()));
    }

    @ExceptionHandler({DuplicateResourceException.class, EmailAlreadyExistsException.class})
    public ResponseEntity<Map<String, Object>> handleConflict(RuntimeException ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.CONFLICT;
        return ResponseEntity.status(status).body(buildErrorBody(status, ex.getMessage(), request.getRequestURI()));
    }

    @ExceptionHandler({UsuarioInactiveException.class, BarbeiroInactiveException.class, ServicoInactiveException.class, InvalidTokenException.class, InvalidCredentialsException.class})
    public ResponseEntity<Map<String, Object>> handleDomainBadRequest(FastCutException ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        return ResponseEntity.status(status).body(buildErrorBody(status, ex.getMessage(), request.getRequestURI()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        Map<String, Object> body = buildErrorBody(status, "Erro de validação", request.getRequestURI());

        List<Map<String, Object>> errors = ex.getBindingResult().getFieldErrors().stream()
                .map(err -> {
                    Map<String, Object> e = new HashMap<>();
                    e.put("field", err.getField());
                    e.put("message", err.getDefaultMessage());
                    e.put("rejectedValue", err.getRejectedValue());
                    return e;
                })
                .collect(Collectors.toList());

        body.put("errors", errors);
        return ResponseEntity.status(status).body(body);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Map<String, Object>> handleConstraintViolation(ConstraintViolationException ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        Map<String, Object> body = buildErrorBody(status, "Erro de validação", request.getRequestURI());

        List<Map<String, Object>> errors = ex.getConstraintViolations().stream()
                .map(this::toErrorMap)
                .collect(Collectors.toList());

        body.put("errors", errors);
        return ResponseEntity.status(status).body(body);
    }

    private Map<String, Object> toErrorMap(ConstraintViolation<?> violation) {
        Map<String, Object> e = new HashMap<>();
        e.put("property", violation.getPropertyPath().toString());
        e.put("message", violation.getMessage());
        e.put("invalidValue", violation.getInvalidValue());
        return e;
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGeneric(Exception ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        return ResponseEntity.status(status).body(buildErrorBody(status, ex.getMessage(), request.getRequestURI()));
    }
}