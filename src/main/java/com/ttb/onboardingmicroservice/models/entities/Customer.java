package com.ttb.onboardingmicroservice.models.entities;

import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;
import javax.persistence.Table;

import com.ttb.onboardingmicroservice.models.enumerations.CustomerStatus;

@Entity
@Table(name = "customer_profile")
public class Customer {
  @Id
  @Column(name = "id_number", length = 13)
  private String idNumber;

  @Enumerated(EnumType.STRING)
  @Column(name = "status", nullable = false)
  private CustomerStatus status;

  @Column(name = "first_name_en")
  private String firstNameEn;

  @Column(name = "last_name_en")
  private String lastNameEn;

  @Column(name = "first_name_th")
  private String firstNameTh;

  @Column(name = "last_name_th")
  private String lastNameTh;

  @Column(name = "birth_date")
  private String birthDate;

  @Column(name = "mobile_no")
  private String mobileNo;

  @Column(name = "email")
  private String email;

  @Column(name = "image_url")
  private String imageUrl;

  @Column(name = "register_date", nullable = false, updatable = false)
  private String registerDate;

  @Column(name = "update_date", nullable = false)
  private String updateDate;

  @PrePersist
  private void onCreate() {
    registerDate = getDateTimeNow();
    updateDate = registerDate;
  }

  @PreUpdate
  private void onUpdate() {
    updateDate = getDateTimeNow();
  }

  private String getDateTimeNow() {
    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    Instant instant = LocalDateTime.now().atZone(ZoneId.systemDefault()).toInstant();
    Date date = Date.from(instant);
    return formatter.format(date);
  }

  public Customer() {
  }

  public Customer(String idNumber) {
    this.idNumber = idNumber;
    this.status = CustomerStatus.ACTIVE;
  }

  public Customer(String idNumber, String firstNameEn, String lastNameEn, String firstNameTh, String lastNameTh,
      String birthDate, String mobileNo, String email, String imageUrl) {
    this.idNumber = idNumber;
    this.status = CustomerStatus.ACTIVE;
    this.firstNameEn = firstNameEn;
    this.lastNameEn = lastNameEn;
    this.firstNameTh = firstNameTh;
    this.lastNameTh = lastNameTh;
    this.birthDate = birthDate;
    this.mobileNo = mobileNo;
    this.email = email;
    this.imageUrl = imageUrl;
  }

  public String getIdNumber() {
    return this.idNumber;
  }

  public void setIdNumber(String idNumber) {
    this.idNumber = idNumber;
  }

  public CustomerStatus getStatus() {
    return this.status;
  }

  public void setStatus(CustomerStatus status) {
    this.status = status;
  }

  public String getFirstNameEn() {
    return this.firstNameEn;
  }

  public void setFirstNameEn(String firstNameEn) {
    this.firstNameEn = firstNameEn;
  }

  public String getLastNameEn() {
    return this.lastNameEn;
  }

  public void setLastNameEn(String lastNameEn) {
    this.lastNameEn = lastNameEn;
  }

  public String getFirstNameTh() {
    return this.firstNameTh;
  }

  public void setFirstNameTh(String firstNameTh) {
    this.firstNameTh = firstNameTh;
  }

  public String getLastNameTh() {
    return this.lastNameTh;
  }

  public void setLastNameTh(String lastNameTh) {
    this.lastNameTh = lastNameTh;
  }

  public String getBirthDate() {
    return this.birthDate;
  }

  public void setBirthDate(String birthDate) {
    this.birthDate = birthDate;
  }

  public String getMobileNo() {
    return this.mobileNo;
  }

  public void setMobileNo(String mobileNo) {
    this.mobileNo = mobileNo;
  }

  public String getEmail() {
    return this.email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getImageUrl() {
    return this.imageUrl;
  }

  public void setImageUrl(String imageUrl) {
    this.imageUrl = imageUrl;
  }

  public String getRegisterDate() {
    return this.registerDate;
  }

  public void setRegisterDate(String registerDate) {
    this.registerDate = registerDate;
  }

  public String getUpdateDate() {
    return this.updateDate;
  }

  public void setUpdateDate(String updateDate) {
    this.updateDate = updateDate;
  }
}
