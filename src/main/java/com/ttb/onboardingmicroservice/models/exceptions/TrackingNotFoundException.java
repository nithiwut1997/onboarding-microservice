package com.ttb.onboardingmicroservice.models.exceptions;

public class TrackingNotFoundException extends RuntimeException {
  public TrackingNotFoundException() {
    super("Tracking not found");
  }
}
