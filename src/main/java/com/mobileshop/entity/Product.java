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
public class Product {
 @Id
 @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;

 @NotBlank
 @Column(unique=true)
 private String sku;

 @NotBlank
 private String name;

 private String brand, model;

 private Long categoryId;

 @PositiveOrZero
 private BigDecimal purchasePrice=BigDecimal.ZERO;

 @NotNull
 @Positive
 private BigDecimal sellingPrice;

 @NotNull
 @PositiveOrZero
 private BigDecimal gstRate;

 @PositiveOrZero
 private int stock;

 private int lowStockLevel=3;

 private boolean active=true;

 public Product(){}

 public Product(Long id, String name, String sku, String brand, String model, BigDecimal purchasePrice, Long categoryId, BigDecimal sellingPrice, BigDecimal gstRate, int stock, int lowStockLevel, boolean active) {
  this.id = id;
  this.name = name;
  this.sku = sku;
  this.brand = brand;
  this.model = model;
  this.purchasePrice = purchasePrice;
  this.categoryId = categoryId;
  this.sellingPrice = sellingPrice;
  this.gstRate = gstRate;
  this.stock = stock;
  this.lowStockLevel = lowStockLevel;
  this.active = active;
 }

 public Long getId() {
  return id;
 }

 public void setId(Long id) {
  this.id = id;
 }

 public @NotBlank String getSku() {
  return sku;
 }

 public void setSku(@NotBlank String sku) {
  this.sku = sku;
 }

 public @NotBlank String getName() {
  return name;
 }

 public void setName(@NotBlank String name) {
  this.name = name;
 }

 public String getBrand() {
  return brand;
 }

 public void setBrand(String brand) {
  this.brand = brand;
 }

 public String getModel() {
  return model;
 }

 public void setModel(String model) {
  this.model = model;
 }

 public Long getCategoryId() {
  return categoryId;
 }

 public void setCategoryId(Long categoryId) {
  this.categoryId = categoryId;
 }

 public @PositiveOrZero BigDecimal getPurchasePrice() {
  return purchasePrice;
 }

 public void setPurchasePrice(@PositiveOrZero BigDecimal purchasePrice) {
  this.purchasePrice = purchasePrice;
 }

 public @NotNull @Positive BigDecimal getSellingPrice() {
  return sellingPrice;
 }

 public void setSellingPrice(@NotNull @Positive BigDecimal sellingPrice) {
  this.sellingPrice = sellingPrice;
 }

 public @NotNull @PositiveOrZero BigDecimal getGstRate() {
  return gstRate;
 }

 public void setGstRate(@NotNull @PositiveOrZero BigDecimal gstRate) {
  this.gstRate = gstRate;
 }

 @PositiveOrZero
 public int getStock() {
  return stock;
 }

 public void setStock(@PositiveOrZero int stock) {
  this.stock = stock;
 }

 public int getLowStockLevel() {
  return lowStockLevel;
 }

 public void setLowStockLevel(int lowStockLevel) {
  this.lowStockLevel = lowStockLevel;
 }

 public boolean isActive() {
  return active;
 }

 public void setActive(boolean active) {
  this.active = active;
 }

 @Override
 public String toString() {
  return "Product{" +
          "id=" + id +
          ", sku='" + sku + '\'' +
          ", name='" + name + '\'' +
          ", brand='" + brand + '\'' +
          ", model='" + model + '\'' +
          ", categoryId=" + categoryId +
          ", purchasePrice=" + purchasePrice +
          ", sellingPrice=" + sellingPrice +
          ", gstRate=" + gstRate +
          ", stock=" + stock +
          ", lowStockLevel=" + lowStockLevel +
          ", active=" + active +
          '}';
 }
}
