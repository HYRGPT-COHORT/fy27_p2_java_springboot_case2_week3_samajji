package com.deloitte.project.exceptions;

import java.time.Instant;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

/**
 * Global exception handler for project service.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

 private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);
 private final MessageSource messageSource;

 public GlobalExceptionHandler(MessageSource messageSource) {
     this.messageSource = messageSource;
 }

 @ExceptionHandler(ProjectNotFoundException.class)
 public ResponseEntity<Object> handleNotFound(ProjectNotFoundException ex) {
     return build(HttpStatus.NOT_FOUND, ex.getMessage());
 }

 @ExceptionHandler(ProjectAlreadyExistsException.class)
 public ResponseEntity<Object> handleConflict(ProjectAlreadyExistsException ex) {
     return build(HttpStatus.CONFLICT, ex.getMessage());   // 409
 }

 @ExceptionHandler(MethodArgumentNotValidException.class)
 public ResponseEntity<Object> handleValidation(MethodArgumentNotValidException ex) {
     Map<String, String> fields = new HashMap<>();
     ex.getBindingResult().getFieldErrors()
             .forEach(e -> fields.put(e.getField(), e.getDefaultMessage()));
     String message = messageSource.getMessage("error.validation.failed", null, "Validation failed", Locale.getDefault());
     Map<String, Object> body = baseBody(HttpStatus.BAD_REQUEST, message);
     body.put("fieldErrors", fields);
     return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
 }

 @ExceptionHandler(HttpMessageNotReadableException.class)
 public ResponseEntity<Object> handleUnreadable(HttpMessageNotReadableException ex) {
     return build(HttpStatus.BAD_REQUEST, "Request body is missing or not valid JSON");
 }

 @ExceptionHandler(MethodArgumentTypeMismatchException.class)
 public ResponseEntity<Object> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
     String msg = "'" + ex.getValue() + "' is not a valid value for '" + ex.getName() + "'";
     return build(HttpStatus.BAD_REQUEST, msg);
 }

 @ExceptionHandler(Exception.class)
 public ResponseEntity<Object> handleGeneric(Exception ex) {
     log.error("Unhandled exception", ex);
     return build(HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected error occurred");
 }

 private Map<String, Object> baseBody(HttpStatus status, String message) {
     Map<String, Object> body = new LinkedHashMap<>();
     body.put("timestamp", Instant.now().toString());
     body.put("status", status.value());
     body.put("error", status.getReasonPhrase());
     body.put("message", message);
     return body;
 }

 private ResponseEntity<Object> build(HttpStatus status, String message) {
     return new ResponseEntity<>(baseBody(status, message), status);
 }
}