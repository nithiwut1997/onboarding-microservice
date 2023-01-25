package com.ttb.onboardingmicroservice.kafka.consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.ttb.onboardingmicroservice.models.requests.CustomerRequest;
import com.ttb.onboardingmicroservice.services.interfaces.CustomerService;

@Service
public class CustomerRegisterConsumer {
  private static final String TOPIC = "customer_register";

  @Autowired
  private CustomerService customerService;

  @KafkaListener(topics = TOPIC, groupId = "myGroup")
  public void consume(CustomerRequest data) {
    customerService.registerCustomer(data);
  }
}
