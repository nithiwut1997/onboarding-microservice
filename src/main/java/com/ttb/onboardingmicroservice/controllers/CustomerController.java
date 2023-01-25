package com.ttb.onboardingmicroservice.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ttb.onboardingmicroservice.kafka.producer.CustomerRegisterProducer;
import com.ttb.onboardingmicroservice.models.entities.Customer;
import com.ttb.onboardingmicroservice.models.entities.Tracking;
import com.ttb.onboardingmicroservice.models.requests.CustomerRequest;
import com.ttb.onboardingmicroservice.models.responses.SuccessResponse;
import com.ttb.onboardingmicroservice.services.interfaces.CustomerService;
import com.ttb.onboardingmicroservice.services.interfaces.TrackingService;

@RestController
public class CustomerController {
  @Autowired
  private CustomerService customerService;

  @Autowired
  private CustomerRegisterProducer customerRegisterProducer;

  @Autowired
  private TrackingService trackingService;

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
    Tracking tracking = trackingService.initializeAndSave();
    request.setRequestId(tracking.getRequestId());
    customerRegisterProducer.produce(request);
    return new SuccessResponse("Customer successfully registered");
  }
}