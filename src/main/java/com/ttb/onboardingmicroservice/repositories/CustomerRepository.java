package com.ttb.onboardingmicroservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ttb.onboardingmicroservice.models.entities.Customer;

public interface CustomerRepository extends JpaRepository<Customer, String> {
  
}
