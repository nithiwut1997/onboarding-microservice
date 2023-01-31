package com.ttb.onboardingmicroservice.services.interfaces;

import java.util.List;

import com.ttb.onboardingmicroservice.models.entities.Customer;
import com.ttb.onboardingmicroservice.models.requests.CustomerRequest;
import com.ttb.onboardingmicroservice.models.responses.CustomerResponse;

public interface CustomerService {
  List<Customer> findAll();

  CustomerResponse getCustomerById(String idNumber);

  void registerCustomer(CustomerRequest request);
}
