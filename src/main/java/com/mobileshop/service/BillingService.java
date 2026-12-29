package com.mobileshop.service;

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

@Service @RequiredArgsConstructor
public class BillingService {
  private final ProductRepository products; private final InvoiceRepository invoices; private final ShopSettingsRepository settings;
  public record Line(@NotNull Long productId, @Min(1) int quantity, @PositiveOrZero BigDecimal discount) {}
  public record SaleRequest(String customerName, String customerMobile, String stateCode, @NotBlank String paymentMode, @NotEmpty List<@Valid Line> items) {}
  private static BigDecimal money(BigDecimal v){ return v.setScale(2, RoundingMode.HALF_UP); }

  @Transactional
  public Invoice sell(SaleRequest req){
    ShopSettings shop = settings.lock(1L).orElseThrow();
    Invoice inv = new Invoice();
    String state = req.stateCode()==null || req.stateCode().isBlank() ? shop.getStateCode() : req.stateCode();
    BigDecimal taxable=BigDecimal.ZERO, tax=BigDecimal.ZERO, disc=BigDecimal.ZERO;
    for (Line l : req.items().stream().sorted(Comparator.comparing(Line::productId)).toList()) {
      Product p = products.lock(l.productId()).orElseThrow(() -> new NoSuchElementException("Product not found"));
      if (!p.isActive() || p.getStock() < l.quantity()) throw new IllegalStateException("Not enough stock for "+p.getName());
      BigDecimal d = l.discount()==null ? BigDecimal.ZERO : l.discount();
      BigDecimal base = money(p.getSellingPrice().multiply(BigDecimal.valueOf(l.quantity())).subtract(d));
      if (base.signum()<0) throw new IllegalStateException("Discount is more than the price of "+p.getName());
      BigDecimal t = money(base.multiply(p.getGstRate()).movePointLeft(2));
      p.setStock(p.getStock()-l.quantity());
      InvoiceItem i = new InvoiceItem();
      i.setProductId(p.getId()); i.setProductName(p.getName()); i.setQuantity(l.quantity());
      i.setPrice(p.getSellingPrice()); i.setDiscount(d); i.setGstRate(p.getGstRate());
      i.setTaxable(base); i.setTax(t); i.setTotal(base.add(t)); inv.getItems().add(i);
      taxable=taxable.add(base); tax=tax.add(t); disc=disc.add(d);
    }
    boolean local = state.equals(shop.getStateCode());
    BigDecimal half = money(tax.divide(BigDecimal.valueOf(2)));
    inv.setCgst(local?half:BigDecimal.ZERO); inv.setSgst(local?tax.subtract(half):BigDecimal.ZERO); inv.setIgst(local?BigDecimal.ZERO:tax);
    inv.setTaxable(taxable); inv.setDiscount(disc); inv.setGrandTotal(taxable.add(tax));
    inv.setInvoiceNo(shop.getInvoicePrefix()+"-"+String.format("%05d", shop.getNextNumber()));
    shop.setNextNumber(shop.getNextNumber()+1);
    inv.setCreatedAt(LocalDateTime.now()); inv.setStateCode(state); inv.setPaymentMode(req.paymentMode());
    inv.setCustomerName(req.customerName()); inv.setCustomerMobile(req.customerMobile());
    return invoices.save(inv);
  }

  @Transactional
  public Invoice cancel(Long id){
    settings.lock(1L);
    Invoice inv = invoices.findById(id).orElseThrow();
    if ("CANCELLED".equals(inv.getStatus())) throw new IllegalStateException("Invoice is already cancelled");
    inv.getItems().forEach(i -> { Product p=products.lock(i.getProductId()).orElseThrow(); p.setStock(p.getStock()+i.getQuantity()); });
    inv.setStatus("CANCELLED"); return inv;
  }
}
