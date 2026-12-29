package com.mobileshop.entity;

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

@Entity @Data
public class InvoiceItem {
 @Id
 @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;

 private Long productId;

 private String productName;

 private int quantity;

 private BigDecimal price, discount, gstRate, taxable, tax, total;

 public InvoiceItem(Long id, Long productId, String productName, BigDecimal price, int quantity, BigDecimal discount, BigDecimal total, BigDecimal taxable, BigDecimal gstRate, BigDecimal tax) {
  this.id = id;
  this.productId = productId;
  this.productName = productName;
  this.price = price;
  this.quantity = quantity;
  this.discount = discount;
  this.total = total;
  this.taxable = taxable;
  this.gstRate = gstRate;
  this.tax = tax;
 }

 public InvoiceItem(){}

 public Long getId() {
  return id;
 }

 public void setId(Long id) {
  this.id = id;
 }

 public int getQuantity() {
  return quantity;
 }

 public void setQuantity(int quantity) {
  this.quantity = quantity;
 }

 public String getProductName() {
  return productName;
 }

 public void setProductName(String productName) {
  this.productName = productName;
 }

 public Long getProductId() {
  return productId;
 }

 public void setProductId(Long productId) {
  this.productId = productId;
 }

 public BigDecimal getDiscount() {
  return discount;
 }

 public void setDiscount(BigDecimal discount) {
  this.discount = discount;
 }

 public BigDecimal getTaxable() {
  return taxable;
 }

 public void setTaxable(BigDecimal taxable) {
  this.taxable = taxable;
 }

 public BigDecimal getTax() {
  return tax;
 }

 public void setTax(BigDecimal tax) {
  this.tax = tax;
 }

 public BigDecimal getTotal() {
  return total;
 }

 public void setTotal(BigDecimal total) {
  this.total = total;
 }

 public BigDecimal getPrice() {
  return price;
 }

 public void setPrice(BigDecimal price) {
  this.price = price;
 }

 public BigDecimal getGstRate() {
  return gstRate;
 }

 public void setGstRate(BigDecimal gstRate) {
  this.gstRate = gstRate;
 }

 @Override
 public String toString() {
  return "InvoiceItem{" +
          "id=" + id +
          ", productId=" + productId +
          ", productName='" + productName + '\'' +
          ", quantity=" + quantity +
          ", price=" + price +
          ", discount=" + discount +
          ", gstRate=" + gstRate +
          ", taxable=" + taxable +
          ", tax=" + tax +
          ", total=" + total +
          '}';
 }
}
