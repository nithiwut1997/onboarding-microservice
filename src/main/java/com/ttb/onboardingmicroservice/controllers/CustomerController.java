package com.ttb.onboardingmicroservice.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ttb.onboardingmicroservice.constants.Constants;
import com.ttb.onboardingmicroservice.kafka.producer.CustomerRegisterProducer;
import com.ttb.onboardingmicroservice.models.entities.Customer;
import com.ttb.onboardingmicroservice.models.exceptions.CustomerUnprocessableException;
import com.ttb.onboardingmicroservice.models.requests.CustomerRequest;
import com.ttb.onboardingmicroservice.models.responses.CustomerResponse;
import com.ttb.onboardingmicroservice.models.responses.SuccessResponse;
import com.ttb.onboardingmicroservice.services.interfaces.CustomerService;
import com.ttb.onboardingmicroservice.services.interfaces.ValidationService;

@RestController
@CrossOrigin(origins = Constants.FRONTEND_URL)
public class CustomerController {
  @Autowired
  private CustomerService customerService;

  @Autowired
  private CustomerRegisterProducer customerRegisterProducer;

  @Autowired
  private ValidationService validationService;

  @GetMapping("/v1/customers/all")
  public List<Customer> getAllCustomer() {
    return customerService.findAll();
  }

  @GetMapping("/v1/customers/{idNumber}")
  public CustomerResponse getCustomerById(@PathVariable String idNumber) {
    return customerService.getCustomerById(idNumber);
  }

  @PostMapping("/v1/customers/register")
  public SuccessResponse registerCustomer(@RequestBody CustomerRequest request) {
    if (!validationService.validateIdNumber(request.getIdNumber())
        || !validationService.validateEngAlphabet(request.getFirstNameEn())
        || !validationService.validateEngAlphabet(request.getLastNameEn())
        || !validationService.validateThaiAlphabet(request.getFirstNameTh())
        || !validationService.validateThaiAlphabet(request.getLastNameTh())
        || !validationService.validateMobileNo(request.getMobileNo())
        || !validationService.validateEmail(request.getEmail())) {
      throw new CustomerUnprocessableException();
    }

    UUID requestId = customerRegisterProducer.produce(request);
    return new SuccessResponse(requestId, "Customer successfully published");
  }
}