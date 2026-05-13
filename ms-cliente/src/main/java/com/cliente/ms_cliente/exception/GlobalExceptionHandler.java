package com.cliente.ms_cliente.exception;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;
@RestControllerAdvice // Esta anotación le dice a Spring que escuche todos los controladores

public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> errores = new LinkedHashMap<>(); // Mantiene el orden de los errores

        ex.getBindingResult().getFieldErrors().forEach(error ->
                errores.put(error.getField(), error.getDefaultMessage())); // Captura el campo y el mensaje del DTO

        return ResponseEntity.badRequest().body(errores);
    }
    @ExceptionHandler(RecursoDuplicadoException.class)
    public ResponseEntity<Map<String, String>> handleDuplicado(RecursoDuplicadoException ex) {
        Map<String, String> error = new java.util.HashMap<>();
        error.put("error", ex.getMessage()); // Aquí irá "El cliente con este RUT ya está registrado"

        // Devolvemos 409 Conflict porque es el código estándar para datos que ya existen
        return ResponseEntity.status(org.springframework.http.HttpStatus.CONFLICT).body(error);
    }
}
