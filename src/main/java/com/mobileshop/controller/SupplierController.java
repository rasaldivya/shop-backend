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

@RestController @RequestMapping("/api/suppliers") @RequiredArgsConstructor
public class SupplierController {
  private final SupplierRepository repo;
  @GetMapping public List<Supplier> all(){ return repo.findAll(); }
  @PostMapping public Supplier create(@Valid @RequestBody Supplier body){ body.setId(null); return repo.save(body); }
  @PutMapping("/{id}") public Supplier update(@PathVariable Long id, @Valid @RequestBody Supplier body){
    repo.findById(id).orElseThrow(); body.setId(id); return repo.save(body); }
  @DeleteMapping("/{id}") public void delete(@PathVariable Long id){ repo.deleteById(id); }
}
