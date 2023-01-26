package com.ttb.onboardingmicroservice.repositories;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import com.ttb.onboardingmicroservice.models.entities.Customer;

@DataJpaTest
public class CustomerRepositoryTest {
  @Autowired
  private CustomerRepository customerRepository;

  @Test
  public void findById() {
    String idNumber = "1234567890123";
    Customer customer = new Customer(idNumber);
    customerRepository.save(customer);

    Optional<Customer> result = customerRepository.findById(idNumber);
    assertTrue(result.isPresent());
  }

  @Test
  public void findAll() {
    String idNumber = "1234567890123";
    Customer customer = new Customer(idNumber);
    customerRepository.save(customer);

    List<Customer> result = customerRepository.findAll();
    assertTrue(!result.isEmpty());
  }
}
