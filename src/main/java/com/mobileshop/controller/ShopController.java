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

@RestController @RequestMapping("/api") @RequiredArgsConstructor
public class ShopController {
  private final BillingService billing; private final InvoiceRepository invoices;
  private final ProductRepository products; private final ShopSettingsRepository settings;
  @PostMapping("/sales") public Invoice sell(@Valid @RequestBody BillingService.SaleRequest r){ return billing.sell(r); }
  @GetMapping("/invoices") public List<Invoice> list(){ return invoices.findAll(org.springframework.data.domain.Sort.by("id").descending()); }
  @PostMapping("/invoices/{id}/cancel") public Invoice cancel(@PathVariable Long id){ return billing.cancel(id); }
  @PostMapping("/products/{id}/stock-in") @Transactional
  public Product stockIn(@PathVariable Long id, @RequestParam int quantity){
    if (quantity<1) throw new IllegalStateException("Quantity must be at least 1");
    Product p=products.lock(id).orElseThrow(); p.setStock(p.getStock()+quantity); return p; }
  @GetMapping("/dashboard") public Map<String,Object> dashboard(){
    var today=LocalDate.now();
    var sales=invoices.findByCreatedAtBetweenOrderByIdDesc(today.atStartOfDay(), today.plusDays(1).atStartOfDay()).stream().filter(i->"COMPLETED".equals(i.getStatus())).toList();
    var active=products.findAll().stream().filter(Product::isActive).toList();
    return Map.of("bills",sales.size(), "revenue",sales.stream().map(Invoice::getGrandTotal).reduce(BigDecimal.ZERO,BigDecimal::add),
      "products",active.size(), "lowStock",active.stream().filter(p->p.getStock()<=p.getLowStockLevel()).toList()); }
  @GetMapping("/settings") public ShopSettings get(){ return settings.findById(1L).orElseThrow(); }
  @PutMapping("/settings") @Transactional public ShopSettings put(@RequestBody ShopSettings s){
    var old=settings.lock(1L).orElseThrow(); s.setId(1L); s.setNextNumber(old.getNextNumber()); return settings.save(s); }
}
