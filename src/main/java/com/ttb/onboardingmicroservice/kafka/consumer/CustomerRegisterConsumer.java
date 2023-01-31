package com.ttb.onboardingmicroservice.kafka.consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.ttb.onboardingmicroservice.constants.Constants;
import com.ttb.onboardingmicroservice.models.requests.CustomerRequest;
import com.ttb.onboardingmicroservice.services.interfaces.CustomerService;

@Service
public class CustomerRegisterConsumer {
  @Autowired
  private CustomerService customerService;

  @KafkaListener(topics = Constants.KAFKA_TOPIC, groupId = Constants.KAFKA_CONSUMER_GROUP_ID)
  public void consume(CustomerRequest data) {
    customerService.registerCustomer(data);
  }
}
