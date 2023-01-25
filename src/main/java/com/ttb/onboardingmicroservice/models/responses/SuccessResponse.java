package com.ttb.onboardingmicroservice.models.responses;

import java.util.UUID;

public class SuccessResponse {
  private UUID requestId;
  private String message;

  public SuccessResponse(UUID requestId, String message) {
    this.requestId = requestId;
    this.message = message;
  }

  public SuccessResponse(String message) {
    this.message = message;
  }

  public UUID getRequestId() {
    return this.requestId;
  }

  public void setRequestId(UUID requestId) {
    this.requestId = requestId;
  }

  public String getMessage() {
    return this.message;
  }

  public void setMessage(String message) {
    this.message = message;
  }
}
