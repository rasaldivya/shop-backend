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

@RestController @RequestMapping("/api/customers") @RequiredArgsConstructor
public class CustomerController {
  private final CustomerRepository repo;
  @GetMapping public List<Customer> all(){ return repo.findAll(); }
  @PostMapping public Customer create(@Valid @RequestBody Customer body){ body.setId(null); return repo.save(body); }
  @PutMapping("/{id}") public Customer update(@PathVariable Long id, @Valid @RequestBody Customer body){
    repo.findById(id).orElseThrow(); body.setId(id); return repo.save(body); }
  @DeleteMapping("/{id}") public void delete(@PathVariable Long id){ repo.deleteById(id); }
}
