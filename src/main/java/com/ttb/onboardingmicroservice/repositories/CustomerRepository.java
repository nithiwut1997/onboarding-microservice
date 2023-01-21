package com.ttb.onboardingmicroservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ttb.onboardingmicroservice.models.entities.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, String> {
  
}
