package com.ttb.onboardingmicroservice.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ttb.onboardingmicroservice.models.entities.Customer;
import com.ttb.onboardingmicroservice.models.requests.CustomerRequest;
import com.ttb.onboardingmicroservice.models.requests.CustomerVerifyRequest;
import com.ttb.onboardingmicroservice.models.responses.SuccessResponse;
import com.ttb.onboardingmicroservice.services.interfaces.CustomerService;

@RestController
public class CustomerController {
  @Autowired
  private CustomerService customerService;

  @GetMapping("/v1/customers/all")
  public List<Customer> getAllCustomer() {
    return customerService.findAll();
  }

  @GetMapping("/v1/customers/{idNumber}")
  public Customer getCustomerById(@PathVariable String idNumber) {
    return customerService.findById(idNumber);
  }

  @PostMapping("/v1/customers/register")
  public SuccessResponse registerCustomer(@RequestBody CustomerRequest request) {
    customerService.registerCustomer(request);
    return new SuccessResponse("Customer successfully registered");
  }

  @PutMapping("/v1/customers/verify")
  public SuccessResponse verifyCustomer(@RequestBody CustomerVerifyRequest request) {
    customerService.verifyCustomer(request);
    return new SuccessResponse("Customer success verified");
  }
}