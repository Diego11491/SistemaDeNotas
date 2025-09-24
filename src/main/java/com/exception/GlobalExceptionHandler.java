package com.supermercado.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
  private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

  @ExceptionHandler(NegocioException.class)
  public ResponseEntity<Map<String,String>> negocio(NegocioException ex){
    return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
  }

  @ExceptionHandler({MethodArgumentTypeMismatchException.class, IllegalArgumentException.class})
  public ResponseEntity<Map<String,String>> badReq(Exception ex){
    return ResponseEntity.badRequest().body(Map.of("error", "Datos inválidos"));
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<Map<String,String>> general(Exception ex){
    log.error("Error no controlado", ex);
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
        .body(Map.of("error", "Ocurrió un error. Intenta más tarde."));
  }
}
