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
public class Supplier {
 @Id
 @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;

 @NotBlank
 private String name;

 private String mobile, address, gstin;

 public Supplier(Long id, String name, String mobile, String gstin, String address) {
  this.id = id;
  this.name = name;
  this.mobile = mobile;
  this.gstin = gstin;
  this.address = address;
 }

 public Supplier(){}

 public Long getId() {
  return id;
 }

 public void setId(Long id) {
  this.id = id;
 }

 public @NotBlank String getName() {
  return name;
 }

 public void setName(@NotBlank String name) {
  this.name = name;
 }

 public String getMobile() {
  return mobile;
 }

 public void setMobile(String mobile) {
  this.mobile = mobile;
 }

 public String getAddress() {
  return address;
 }

 public void setAddress(String address) {
  this.address = address;
 }

 public String getGstin() {
  return gstin;
 }

 public void setGstin(String gstin) {
  this.gstin = gstin;
 }

 @Override
 public String
 toString() {
  return "Supplier{" +
          "id=" + id +
          ", name='" + name + '\'' +
          ", mobile='" + mobile + '\'' +
          ", address='" + address + '\'' +
          ", gstin='" + gstin + '\'' +
          '}';
 }
}
