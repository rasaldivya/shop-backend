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
public class ShopSettings {
 @Id
 @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;

 private String shopName="My Shop", address="", gstin="", stateCode="27", invoicePrefix="INV";

 private long nextNumber=1;

 public ShopSettings(){}

 public ShopSettings(Long id, String address, String gstin, String stateCode, String invoicePrefix, long nextNumber, String shopName) {
  this.id = id;
  this.address = address;
  this.gstin = gstin;
  this.stateCode = stateCode;
  this.invoicePrefix = invoicePrefix;
  this.nextNumber = nextNumber;
  this.shopName = shopName;
 }

 public Long getId() {
  return id;
 }

 public void setId(Long id) {
  this.id = id;
 }

 public String getShopName() {
  return shopName;
 }

 public void setShopName(String shopName) {
  this.shopName = shopName;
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

 public String getInvoicePrefix() {
  return invoicePrefix;
 }

 public void setInvoicePrefix(String invoicePrefix) {
  this.invoicePrefix = invoicePrefix;
 }

 public long getNextNumber() {
  return nextNumber;
 }

 public void setNextNumber(long nextNumber) {
  this.nextNumber = nextNumber;
 }

 @Override
 public String toString() {
  return "ShopSettings{" +
          "id=" + id +
          ", shopName='" + shopName + '\'' +
          ", address='" + address + '\'' +
          ", gstin='" + gstin + '\'' +
          ", stateCode='" + stateCode + '\'' +
          ", invoicePrefix='" + invoicePrefix + '\'' +
          ", nextNumber=" + nextNumber +
          '}';
 }
}
