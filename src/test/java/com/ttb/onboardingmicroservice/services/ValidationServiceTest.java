package com.ttb.onboardingmicroservice.services;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import com.ttb.onboardingmicroservice.services.interfaces.ValidationService;

@ExtendWith(SpringExtension.class)
public class ValidationServiceTest {

  @Test
  public void validateIdNumber() {
    String idNumber1 = "";
    String idNumber2 = "1";
    String idNumber3 = "12345678901111";
    String idNumber4 = "3427193302451";
    String idNumber5 = "3427193302452";
    String idNumber6 = "AAAAAA@AAA123";

    ValidationService validationService = new ValidationServiceImpl();
    assertTrue(!validationService.validateIdNumber(idNumber1));
    assertTrue(!validationService.validateIdNumber(idNumber2));
    assertTrue(!validationService.validateIdNumber(idNumber3));
    assertTrue(validationService.validateIdNumber(idNumber4));
    assertTrue(!validationService.validateIdNumber(idNumber5));
    assertTrue(!validationService.validateIdNumber(idNumber6));
  }

  @Test
  public void validateEngAlphabet() {
    String alphabet1 = "";
    String alphabet2 = "Nithiwut Test";
    String alphabet3 = "ทดสอบ";
    String alString4 = "Nithiwut";

    ValidationService validationService = new ValidationServiceImpl();
    assertTrue(!validationService.validateEngAlphabet(alphabet1));
    assertTrue(!validationService.validateEngAlphabet(alphabet2));
    assertTrue(!validationService.validateEngAlphabet(alphabet3));
    assertTrue(validationService.validateEngAlphabet(alString4));
  }

  @Test
  public void validateThaiAlphabet() {
    String alphabet1 = "";
    String alphabet2 = "Nithiwut Test";
    String alphabet3 = "ทดสอบ";
    String alString4 = "Nithiwut";

    ValidationService validationService = new ValidationServiceImpl();
    assertTrue(!validationService.validateThaiAlphabet(alphabet1));
    assertTrue(!validationService.validateThaiAlphabet(alphabet2));
    assertTrue(validationService.validateThaiAlphabet(alphabet3));
    assertTrue(!validationService.validateThaiAlphabet(alString4));
  }

  @Test
  public void validateMobileNo() {
    String mobileNo1 = "";
    String mobileNo2 = "123456789";
    String mobileNo3 = "023442344";
    String mobileNo4 = "0882122222";

    ValidationService validationService = new ValidationServiceImpl();
    assertTrue(!validationService.validateMobileNo(mobileNo1));
    assertTrue(!validationService.validateMobileNo(mobileNo2));
    assertTrue(!validationService.validateMobileNo(mobileNo3));
    assertTrue(validationService.validateMobileNo(mobileNo4));
  }

  @Test
  public void validateEmail() {
    String email1 = "";
    String email2 = "onboarding.t";
    String email3 = "onboarding.t@validate.";
    String email4 = "onboarding.test@validate.co.th";
    String email5 = "onboarding.test@validate.com";

    ValidationService validationService = new ValidationServiceImpl();
    assertTrue(!validationService.validateEmail(email1));
    assertTrue(!validationService.validateEmail(email2));
    assertTrue(!validationService.validateEmail(email3));
    assertTrue(validationService.validateEmail(email4));
    assertTrue(validationService.validateEmail(email5));
  }
}
