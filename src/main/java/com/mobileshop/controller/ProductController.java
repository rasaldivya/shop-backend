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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.*;
import org.springframework.http.*;
import org.springframework.stereotype.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
  @Autowired
  private  ProductRepository repo;

  @GetMapping
  public List<Product> all(){
    return repo.findAll();
  }

  @PostMapping
  public Product create(@Valid @RequestBody Product body){
    body.setId(null); return repo.save(body);
  }

  @PutMapping("/{id}")
  public Product update(@PathVariable Long id, @Valid @RequestBody Product body){
    var old=repo.findById(id).orElseThrow();
    body.setStock(old.getStock()); body.setId(id);
    return repo.save(body);
  }

  @DeleteMapping("/{id}")
  public void delete(@PathVariable Long id){
    var x=repo.findById(id).orElseThrow();
    x.setActive(false); repo.save(x); }
}
