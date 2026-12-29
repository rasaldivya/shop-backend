package com.mobileshop.exception;

import com.mobileshop.entity.*;
import com.mobileshop.repository.*;
import com.mobileshop.service.*;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import lombok.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.http.*;
import org.springframework.stereotype.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class ApiErrors {
  private ResponseEntity<Map<String,String>> err(HttpStatus s, String m){ return ResponseEntity.status(s).body(Map.of("message",m)); }
  @ExceptionHandler(IllegalStateException.class) ResponseEntity<?> rule(Exception e){ return err(HttpStatus.CONFLICT,e.getMessage()); }
  @ExceptionHandler(NoSuchElementException.class) ResponseEntity<?> missing(Exception e){ return err(HttpStatus.NOT_FOUND,"Record not found"); }
  @ExceptionHandler(org.springframework.dao.DataIntegrityViolationException.class) ResponseEntity<?> dup(Exception e){ return err(HttpStatus.CONFLICT,"This value already exists"); }
  @ExceptionHandler(org.springframework.web.bind.MethodArgumentNotValidException.class) ResponseEntity<?> bad(Exception e){ return err(HttpStatus.BAD_REQUEST,"Check the required fields"); }
}
