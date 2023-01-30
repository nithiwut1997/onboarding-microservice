package com.ttb.onboardingmicroservice.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ttb.onboardingmicroservice.models.entities.Customer;
import com.ttb.onboardingmicroservice.models.entities.Tracking;
import com.ttb.onboardingmicroservice.models.exceptions.CustomerAlreadyExistException;
import com.ttb.onboardingmicroservice.models.exceptions.CustomerNotFoundException;
import com.ttb.onboardingmicroservice.models.requests.CustomerRequest;
import com.ttb.onboardingmicroservice.repositories.CustomerRepository;
import com.ttb.onboardingmicroservice.services.interfaces.CustomerService;
import com.ttb.onboardingmicroservice.services.interfaces.EncryptionService;
import com.ttb.onboardingmicroservice.services.interfaces.TrackingService;

@Service
public class CustomerServiceImpl implements CustomerService {
  private String userImageDirectory;

  public CustomerServiceImpl() {
    userImageDirectory = "src/main/resources/user-data/images";
  }

  @Autowired
  private CustomerRepository customerRepository;

  @Autowired
  private EncryptionService encryptionService;

  @Autowired
  private TrackingService trackingService;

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

    Customer customer = result.get();
    String imageUrl = customer.getImageUrl();
    String imageUrlDecrypted = encryptionService.decrypt(imageUrl);
    customer.setImageUrl(imageUrlDecrypted);

    return customer;
  }

  @Override
  public void registerCustomer(CustomerRequest request) {
    String idNumber = request.getIdNumber();
    UUID requestId = request.getRequestId();
    Optional<Customer> result = customerRepository.findById(idNumber);
    Tracking tracking = trackingService.findById(requestId);

    if (result.isPresent()) {
      CustomerAlreadyExistException exception = new CustomerAlreadyExistException();

      tracking.setStatus("Fail");
      tracking.setReason(exception.getMessage());
      trackingService.updateTracking(tracking);

      throw exception;
    }

    String imageEncoded = request.getImageEncoded();
    String imageUrl = userImageDirectory + "/" + requestId.toString() + ".encrypted";
    encryptionService.encrypt(imageEncoded, imageUrl);

    Customer customer = new Customer(
        idNumber,
        request.getFirstNameEn(),
        request.getLastNameEn(),
        request.getFirstNameTh(),
        request.getLastNameTh(),
        request.getBirthDate(),
        request.getMobileNo(),
        request.getEmail(),
        imageUrl);
    customerRepository.save(customer);

    tracking.setStatus("Success");
    tracking.setReason("The customer has been created");
    trackingService.updateTracking(tracking);
  }
}
