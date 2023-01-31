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
import com.ttb.onboardingmicroservice.models.responses.CustomerResponse;
import com.ttb.onboardingmicroservice.repositories.CustomerRepository;
import com.ttb.onboardingmicroservice.services.interfaces.CustomerService;
import com.ttb.onboardingmicroservice.services.interfaces.EncryptionService;
import com.ttb.onboardingmicroservice.services.interfaces.FileManagementService;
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

  @Autowired
  private FileManagementService fileManagementService;

  @Override
  public List<Customer> findAll() {
    return customerRepository.findAll();
  }

  @Override
  public CustomerResponse getCustomerById(String idNumber) {
    Optional<Customer> result = customerRepository.findById(idNumber);

    if (!result.isPresent()) {
      throw new CustomerNotFoundException();
    }

    Customer customer = result.get();
    String imageUrl = customer.getImageUrl();
    String imageUrlDecrypted = encryptionService.decrypt(imageUrl);
    return new CustomerResponse(customer, imageUrlDecrypted);
  }

  @Override
  public void registerCustomer(CustomerRequest request) {
    String idNumber = request.getIdNumber();
    UUID requestId = request.getRequestId();
    Optional<Customer> result = customerRepository.findById(idNumber);
    Tracking tracking = trackingService.findById(requestId);

    if (result.isPresent()) {
      CustomerAlreadyExistException exception = new CustomerAlreadyExistException();
      trackingService.updateTracking(tracking, "Fail", exception.getMessage());
      throw exception;
    }

    String imageEncoded = request.getImageEncoded();
    String imageUrl = saveImage(imageEncoded, tracking);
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
    trackingService.updateTracking(tracking, "Success", "The customer has been created");
  }

  private String getCustomerImageUrl(UUID requestId) {
    return userImageDirectory + "/" + requestId.toString() + ".encrypted";
  }

  private String saveImage(String imageEncoded, Tracking tracking) {
    String imageUrl = getCustomerImageUrl(tracking.getRequestId());
    byte[] outputBytes = encryptionService.encrypt(imageEncoded, imageUrl, tracking);
    fileManagementService.save(imageUrl, outputBytes, tracking);

    return imageUrl;
  }
}
