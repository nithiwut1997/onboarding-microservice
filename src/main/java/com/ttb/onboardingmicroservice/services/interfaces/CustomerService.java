package com.ttb.onboardingmicroservice.services.interfaces;

import java.util.List;

import com.ttb.onboardingmicroservice.models.entities.Customer;

public interface CustomerService {
  List<Customer> findAll();

  Customer findById(String idNumber);
}
