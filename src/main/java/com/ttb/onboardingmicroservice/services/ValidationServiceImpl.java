package com.ttb.onboardingmicroservice.services;

import org.springframework.stereotype.Service;

import com.ttb.onboardingmicroservice.services.interfaces.ValidationService;

@Service
public class ValidationServiceImpl implements ValidationService {
  private String alphabetEngRegex;
  private String alphabetThaiRegex;
  private String mobileNoRegex;
  private String emailRegex;

  public ValidationServiceImpl() {
    alphabetEngRegex = "^[a-zA-Z]*$";
    alphabetThaiRegex = "^[\u0E00-\u0E7f]*$";
    mobileNoRegex = "^(0)[0-9]{9}$";
    emailRegex = "^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+.[a-zA-Z]{2,4}$";
  }

  @Override
  public boolean validateIdNumber(String idNumber) {
    if (idNumber.length() != 13) {
      return false;
    }

    int sum = 0;
    for (int index = 0; index < 12; index++) {
      int digit = Character.getNumericValue(idNumber.charAt(index));
      sum += digit * (13 - index);
    }
    return (11 - sum % 11) % 10 == Character.getNumericValue(idNumber.charAt(12));
  }

  @Override
  public boolean validateEngAlphabet(String alphabet) {
    return (!alphabet.equals(null) && alphabet.matches(alphabetEngRegex));
  }

  @Override
  public boolean validateThaiAlphabet(String alphabet) {
    return (!alphabet.equals(null) && alphabet.matches(alphabetThaiRegex));
  }

  @Override
  public boolean validateMobileNo(String mobileNo) {
    return (!mobileNo.equals(null) && mobileNo.matches(mobileNoRegex));
  }

  @Override
  public boolean validateEmail(String email) {
    return (!email.equals(null) && email.matches(emailRegex));
  }
}
