package com.ttb.onboardingmicroservice.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ttb.onboardingmicroservice.models.entities.Customer;
import com.ttb.onboardingmicroservice.models.enumerations.CustomerStatus;
import com.ttb.onboardingmicroservice.models.exceptions.CustomerAlreadyExistException;
import com.ttb.onboardingmicroservice.models.exceptions.CustomerNotFoundException;
import com.ttb.onboardingmicroservice.models.requests.CustomerRequest;
import com.ttb.onboardingmicroservice.models.requests.CustomerVerifyRequest;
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

  @Override
  public Customer findById(String idNumber) {
    Optional<Customer> result = customerRepository.findById(idNumber);

    if (!result.isPresent()) {
      throw new CustomerNotFoundException();
    }

    return result.get();
  }

  @Override
  public void registerCustomer(CustomerRequest request) {
    String idNumber = request.getIdNumber();
    Optional<Customer> result = customerRepository.findById(idNumber);

    if (result.isPresent()) {
      throw new CustomerAlreadyExistException();
    }

    Customer customer = new Customer(
      idNumber,
      request.getFirstNameEn(),
      request.getLastNameEn(),
      request.getFirstNameTh(),
      request.getLastNameTh(),
      request.getBirthDate(),
      request.getMobileNo(),
      request.getEmail()
    );
    customerRepository.save(customer);
  }

  @Override
  public void verifyCustomer(CustomerVerifyRequest request) {
    String idNumber = request.getIdNumber();
    Optional<Customer> result = customerRepository.findById(idNumber);

    if (!result.isPresent()) {
      throw new CustomerNotFoundException();
    }

    Customer customer = result.get();
    customer.setImageUrl("base64_encrypted");
    customer.setStatus(CustomerStatus.AUTHORIZED);
    customerRepository.save(customer);
  }
}
