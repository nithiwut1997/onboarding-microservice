package com.ttb.onboardingmicroservice.models.responses;

public class SuccessResponse {
  private String message;

  public SuccessResponse(String message) {
    this.message = message;
  }

  public String getMessage() {
    return this.message;
  }

  public void setMessage(String message) {
    this.message = message;
  }
}
