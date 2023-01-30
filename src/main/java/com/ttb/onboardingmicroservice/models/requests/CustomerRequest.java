package com.ttb.onboardingmicroservice.models.requests;

import java.util.Date;
import java.util.UUID;

public class CustomerRequest {
  private UUID requestId;
  private String idNumber;
  private String firstNameEn;
  private String lastNameEn;
  private String firstNameTh;
  private String lastNameTh;
  private Date birthDate;
  private String mobileNo;
  private String email;
  private String imageEncoded;

  public CustomerRequest() {
  }

  public CustomerRequest(UUID requestId, String idNumber, String firstNameEn, String lastNameEn, String firstNameTh,
      String lastNameTh, Date birthDate, String mobileNo, String email, String imageEncoded) {
    this.requestId = requestId;
    this.idNumber = idNumber;
    this.firstNameEn = firstNameEn;
    this.lastNameEn = lastNameEn;
    this.firstNameTh = firstNameTh;
    this.lastNameTh = lastNameTh;
    this.birthDate = birthDate;
    this.mobileNo = mobileNo;
    this.email = email;
    this.imageEncoded = imageEncoded;
  }

  public UUID getRequestId() {
    return this.requestId;
  }

  public void setRequestId(UUID requestId) {
    this.requestId = requestId;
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

  public String getImageEncoded() {
    return this.imageEncoded;
  }

  public void setImageEncoded(String imageEncoded) {
    this.imageEncoded = imageEncoded;
  }
}
