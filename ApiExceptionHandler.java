package com.example.emergency.common;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;import java.util.*;
@RestControllerAdvice
public class ApiExceptionHandler {
  record ErrorResponse(Instant timestamp,int status,String message,Map<String,String> fields){}
  @ExceptionHandler(NotFoundException.class) ResponseEntity<ErrorResponse> missing(NotFoundException e){return response(HttpStatus.NOT_FOUND,e.getMessage(),Map.of());}
  @ExceptionHandler(IllegalArgumentException.class) ResponseEntity<ErrorResponse> bad(IllegalArgumentException e){return response(HttpStatus.BAD_REQUEST,e.getMessage(),Map.of());}
  @ExceptionHandler(MethodArgumentNotValidException.class) ResponseEntity<ErrorResponse> invalid(MethodArgumentNotValidException e){Map<String,String> fields=new LinkedHashMap<>();e.getBindingResult().getFieldErrors().forEach(x->fields.putIfAbsent(x.getField(),x.getDefaultMessage()));return response(HttpStatus.BAD_REQUEST,"Validation failed",fields);}
  private ResponseEntity<ErrorResponse> response(HttpStatus s,String m,Map<String,String> f){return ResponseEntity.status(s).body(new ErrorResponse(Instant.now(),s.value(),m,f));}
}
