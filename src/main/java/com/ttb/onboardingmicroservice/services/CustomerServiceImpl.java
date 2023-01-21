package com.ttb.onboardingmicroservice.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ttb.onboardingmicroservice.models.entities.Customer;
import com.ttb.onboardingmicroservice.repositories.CustomerRepository;
import com.ttb.onboardingmicroservice.services.interfaces.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService {
  @Autowired
  private CustomerRepository customerRepository;

  @Override
  public List<Customer> findAll() {
    return customerRepository.findAll();
  }
}
