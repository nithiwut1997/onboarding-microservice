package com.ttb.onboardingmicroservice.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.ttb.onboardingmicroservice.models.entities.Customer;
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
}