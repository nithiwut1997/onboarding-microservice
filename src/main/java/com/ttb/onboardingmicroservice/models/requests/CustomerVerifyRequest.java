package com.ttb.onboardingmicroservice.models.requests;

public class CustomerVerifyRequest {
  private String idNumber;
  private String imageUrl;

  public CustomerVerifyRequest(String idNumber, String imageUrl) {
    this.idNumber = idNumber;
    this.imageUrl = imageUrl;
  }

  public String getIdNumber() {
    return this.idNumber;
  }

  public void setIdNumber(String idNumber) {
    this.idNumber = idNumber;
  }

  public String getImageUrl() {
    return this.imageUrl;
  }

  public void setImageUrl(String imageUrl) {
    this.imageUrl = imageUrl;
  }
}
