package com.ttb.onboardingmicroservice.services.interfaces;

public interface ValidationService {
  boolean validateIdNumber(String idNumber);

  boolean validateEngAlphabet(String alphabet);

  boolean validateThaiAlphabet(String alphabet);

  boolean validateMobileNo(String mobileNo);

  boolean validateEmail(String email);
}
