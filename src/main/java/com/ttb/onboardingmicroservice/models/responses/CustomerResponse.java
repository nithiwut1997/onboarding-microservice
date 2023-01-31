package com.ttb.onboardingmicroservice.models.responses;

import java.util.Date;

import com.ttb.onboardingmicroservice.models.entities.Customer;
import com.ttb.onboardingmicroservice.models.enumerations.CustomerStatus;

public class CustomerResponse {
  private String idNumber;
  private CustomerStatus status;
  private String firstNameEn;
  private String lastNameEn;
  private String firstNameTh;
  private String lastNameTh;
  private Date birthDate;
  private String mobileNo;
  private String email;
  private String imageEncoded;

  public CustomerResponse() {
  }

  public CustomerResponse(Customer customer, String imageEncoded) {
    idNumber = customer.getIdNumber();
    status = customer.getStatus();
    firstNameEn = customer.getFirstNameEn();
    lastNameEn = customer.getLastNameEn();
    firstNameTh = customer.getFirstNameTh();
    lastNameTh = customer.getLastNameTh();
    birthDate = customer.getBirthDate();
    mobileNo = customer.getMobileNo();
    email = customer.getEmail();
    this.imageEncoded = imageEncoded;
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
