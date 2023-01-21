package com.ttb.onboardingmicroservice.models.entities;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "customer_profile")
public class Customer {
  @Id
  @Column(name = "id_number", length = 13)
  private String idNumber;

  @Column(name = "first_name_en")
  private String firstNameEn;

  @Column(name = "last_name_en")
  private String lastNameEn;

  @Column(name = "first_name_th")
  private String firstNameTh;

  @Column(name = "last_name_th")
  private String lastNameTh;

  @Column(name = "date_of_birth")
  private Date dateOfBirth;

  @Column(name = "mobile_no")
  private String mobileNo;

  @Column(name = "email")
  private String email;

  @Column(name = "image")
  private String image;

  public Customer() {
  }

  public Customer(String idNumber, String firstNameEn, String lastNameEn, String firstNameTh, String lastNameTh, Date dateOfBirth, String mobileNo, String email, String image) {
    this.idNumber = idNumber;
    this.firstNameEn = firstNameEn;
    this.lastNameEn = lastNameEn;
    this.firstNameTh = firstNameTh;
    this.lastNameTh = lastNameTh;
    this.dateOfBirth = dateOfBirth;
    this.mobileNo = mobileNo;
    this.email = email;
    this.image = image;
  }

  public String getIdNumber() {
    return this.idNumber;
  }

  public void setIdNumber(String idNumber) {
    this.idNumber = idNumber;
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

  public Date getDateOfBirth() {
    return this.dateOfBirth;
  }

  public void setDateOfBirth(Date dateOfBirth) {
    this.dateOfBirth = dateOfBirth;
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

  public String getImage() {
    return this.image;
  }

  public void setImage(String image) {
    this.image = image;
  }
}
