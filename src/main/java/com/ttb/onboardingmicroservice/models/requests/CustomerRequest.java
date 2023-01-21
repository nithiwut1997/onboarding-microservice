package com.ttb.onboardingmicroservice.models.requests;

import java.util.Date;

public class CustomerRequest {
  private String idNumber;
  private String firstNameEn;
  private String lastNameEn;
  private String firstNameTh;
  private String lastNameTh;
  private Date birthDate;
  private String mobileNo;
  private String email;
  private String image;

  public CustomerRequest(String idNumber, String firstNameEn, String lastNameEn, String firstNameTh, String lastNameTh, Date birthDate, String mobileNo, String email, String image) {
    this.idNumber = idNumber;
    this.firstNameEn = firstNameEn;
    this.lastNameEn = lastNameEn;
    this.firstNameTh = firstNameTh;
    this.lastNameTh = lastNameTh;
    this.birthDate = birthDate;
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

  public Date getBirthDate() {
    return this.birthDate;
  }

  public void setBirthDate(Date birthDate) {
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

  public String getImage() {
    return this.image;
  }

  public void setImage(String image) {
    this.image = image;
  }
}
