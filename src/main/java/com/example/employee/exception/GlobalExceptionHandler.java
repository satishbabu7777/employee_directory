
package com.example.employee.exception;

import com.example.employee.dto.ApiResponse;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Employee not found
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<String>> handleNotFound(
            ResourceNotFoundException ex) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(new ApiResponse<>(
                ex.getMessage(), null, 404));
    }

    // Duplicate email
    @ExceptionHandler(DuplicateEmailException.class)
    public ResponseEntity<ApiResponse<String>> handleDuplicate(
            DuplicateEmailException ex) {

        return ResponseEntity.status(HttpStatus.CONFLICT)
            .body(new ApiResponse<>(
                ex.getMessage(), null, 409));
    }

    // Validation errors
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<String>> handleValidation(
            MethodArgumentNotValidException ex) {

        String errors = ex.getBindingResult()
            .getFieldErrors()
            .stream()
            .map(error -> error.getField()
                + ": " + error.getDefaultMessage())
            .collect(Collectors.joining(", "));

        return ResponseEntity.badRequest()
            .body(new ApiResponse<>(
                errors, null, 400));
    }

    // Invalid arguments
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<String>> handleBadRequest(
            IllegalArgumentException ex) {

        return ResponseEntity.badRequest()
            .body(new ApiResponse<>(
                ex.getMessage(), null, 400));
    }

    // Database constraint violations
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse<String>> handleIntegrity(
            DataIntegrityViolationException ex) {

        return ResponseEntity.status(HttpStatus.CONFLICT)
            .body(new ApiResponse<>(
                "Database constraint violation",
                null, 409));
    }

    // Generic exception
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<String>> handleGeneric(
            Exception ex) {

        return ResponseEntity.status(
                HttpStatus.INTERNAL_SERVER_ERROR)
            .body(new ApiResponse<>(
                "Internal server error",
                null, 500));
    }
}
