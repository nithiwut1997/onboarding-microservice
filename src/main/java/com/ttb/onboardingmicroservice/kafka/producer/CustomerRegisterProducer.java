package com.ttb.onboardingmicroservice.kafka.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.ttb.onboardingmicroservice.models.requests.CustomerRequest;

@Service
public class CustomerRegisterProducer {
  private static final String TOPIC = "customer_register";

  @Autowired
  private KafkaTemplate<String, CustomerRequest> kafkaTemplate;

  public void produce(CustomerRequest data) {
    kafkaTemplate.send(TOPIC, data);
  }
}
