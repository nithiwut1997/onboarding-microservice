package com.ttb.onboardingmicroservice.services.interfaces;

import java.util.List;

import com.ttb.onboardingmicroservice.models.entities.Customer;
import com.ttb.onboardingmicroservice.models.requests.CustomerRequest;
import com.ttb.onboardingmicroservice.models.requests.CustomerVerifyRequest;

public interface CustomerService {
  List<Customer> findAll();

  Customer findById(String idNumber);

  void registerCustomer(CustomerRequest request);

  void verifyCustomer(CustomerVerifyRequest request);
}
