package com.ttb.onboardingmicroservice.models.exceptions;

public class CustomerAlreadyExistException extends RuntimeException {
  public CustomerAlreadyExistException() {
    super("Customer already exist");
  }
}
