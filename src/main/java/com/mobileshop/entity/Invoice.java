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
public class Invoice {
 @Id
 @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;

 @Column(unique=true)
 private String invoiceNo;

 private LocalDateTime createdAt;
 private String customerName, customerMobile, stateCode, paymentMode, status="COMPLETED";

 private BigDecimal taxable, cgst, sgst, igst, discount, grandTotal;

 @OneToMany(cascade=CascadeType.ALL, fetch=FetchType.EAGER
 ) @JoinColumn(name="invoice_id")
 private List<InvoiceItem> items=new ArrayList<>();

 public Invoice(Long id, String invoiceNo, LocalDateTime createdAt, String customerMobile, String stateCode, String customerName, BigDecimal taxable, String paymentMode, String status, BigDecimal cgst, BigDecimal sgst, BigDecimal igst, BigDecimal discount, BigDecimal grandTotal, List<InvoiceItem> items) {
  this.id = id;
  this.invoiceNo = invoiceNo;
  this.createdAt = createdAt;
  this.customerMobile = customerMobile;
  this.stateCode = stateCode;
  this.customerName = customerName;
  this.taxable = taxable;
  this.paymentMode = paymentMode;
  this.status = status;
  this.cgst = cgst;
  this.sgst = sgst;
  this.igst = igst;
  this.discount = discount;
  this.grandTotal = grandTotal;
  this.items = items;
 }

 public Invoice(){}

 public Long getId() {
  return id;
 }

 public void setId(Long id) {
  this.id = id;
 }

 public String getInvoiceNo() {
  return invoiceNo;
 }

 public void setInvoiceNo(String invoiceNo) {
  this.invoiceNo = invoiceNo;
 }

 public LocalDateTime getCreatedAt() {
  return createdAt;
 }

 public void setCreatedAt(LocalDateTime createdAt) {
  this.createdAt = createdAt;
 }

 public String getCustomerName() {
  return customerName;
 }

 public void setCustomerName(String customerName) {
  this.customerName = customerName;
 }

 public String getStateCode() {
  return stateCode;
 }

 public void setStateCode(String stateCode) {
  this.stateCode = stateCode;
 }

 public String getCustomerMobile() {
  return customerMobile;
 }

 public void setCustomerMobile(String customerMobile) {
  this.customerMobile = customerMobile;
 }

 public String getPaymentMode() {
  return paymentMode;
 }

 public void setPaymentMode(String paymentMode) {
  this.paymentMode = paymentMode;
 }

 public String getStatus() {
  return status;
 }

 public void setStatus(String status) {
  this.status = status;
 }

 public BigDecimal getTaxable() {
  return taxable;
 }

 public void setTaxable(BigDecimal taxable) {
  this.taxable = taxable;
 }

 public BigDecimal getCgst() {
  return cgst;
 }

 public void setCgst(BigDecimal cgst) {
  this.cgst = cgst;
 }

 public BigDecimal getIgst() {
  return igst;
 }

 public void setIgst(BigDecimal igst) {
  this.igst = igst;
 }

 public BigDecimal getSgst() {
  return sgst;
 }

 public void setSgst(BigDecimal sgst) {
  this.sgst = sgst;
 }

 public BigDecimal getGrandTotal() {
  return grandTotal;
 }

 public void setGrandTotal(BigDecimal grandTotal) {
  this.grandTotal = grandTotal;
 }

 public List<InvoiceItem> getItems() {
  return items;
 }

 public void setItems(List<InvoiceItem> items) {
  this.items = items;
 }

 public BigDecimal getDiscount() {
  return discount;
 }

 public void setDiscount(BigDecimal discount) {
  this.discount = discount;
 }

 @Override
 public String toString() {
  return "Invoice{" +
          "id=" + id +
          ", invoiceNo='" + invoiceNo + '\'' +
          ", createdAt=" + createdAt +
          ", customerName='" + customerName + '\'' +
          ", customerMobile='" + customerMobile + '\'' +
          ", stateCode='" + stateCode + '\'' +
          ", paymentMode='" + paymentMode + '\'' +
          ", status='" + status + '\'' +
          ", taxable=" + taxable +
          ", cgst=" + cgst +
          ", sgst=" + sgst +
          ", igst=" + igst +
          ", discount=" + discount +
          ", grandTotal=" + grandTotal +
          ", items=" + items +
          '}';
 }
}
