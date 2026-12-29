package com.mobileshop.controller;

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

@RestController @RequestMapping("/api/categories") @RequiredArgsConstructor
public class CategoryController {
  private final CategoryRepository repo;
  @GetMapping public List<Category> all(){ return repo.findAll(); }
  @PostMapping public Category create(@Valid @RequestBody Category body){ body.setId(null); return repo.save(body); }
  @PutMapping("/{id}") public Category update(@PathVariable Long id, @Valid @RequestBody Category body){
    repo.findById(id).orElseThrow(); body.setId(id); return repo.save(body); }
  @DeleteMapping("/{id}") public void delete(@PathVariable Long id){ var x=repo.findById(id).orElseThrow(); x.setActive(false); repo.save(x); }
}
