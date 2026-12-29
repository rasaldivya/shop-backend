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
public class Customer {
 @Id
 @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;

 @NotBlank
 private String name;

 @NotBlank
 private String mobile;

 private String address, gstin, stateCode;

 public Customer(){}

 public Customer(Long id, String name, String mobile, String address, String gstin, String stateCode) {
  this.id = id;
  this.name = name;
  this.mobile = mobile;
  this.address = address;
  this.gstin = gstin;
  this.stateCode = stateCode;
 }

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

 public @NotBlank String getMobile() {
  return mobile;
 }

 public void setMobile(@NotBlank String mobile) {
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

 public String getStateCode() {
  return stateCode;
 }

 public void setStateCode(String stateCode) {
  this.stateCode = stateCode;
 }

 @Override
 public String toString() {
  return "Customer{" +
          "id=" + id +
          ", name='" + name + '\'' +
          ", mobile='" + mobile + '\'' +
          ", address='" + address + '\'' +
          ", gstin='" + gstin + '\'' +
          ", stateCode='" + stateCode + '\'' +
          '}';
 }
}
