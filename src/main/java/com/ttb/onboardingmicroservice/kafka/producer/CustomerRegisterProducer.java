package com.ttb.onboardingmicroservice.kafka.producer;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.ttb.onboardingmicroservice.models.entities.Tracking;
import com.ttb.onboardingmicroservice.models.requests.CustomerRequest;
import com.ttb.onboardingmicroservice.services.interfaces.TrackingService;

@Service
public class CustomerRegisterProducer {
  private static final String TOPIC = "customer_register";

  @Autowired
  private KafkaTemplate<String, CustomerRequest> kafkaTemplate;

  @Autowired
  private TrackingService trackingService;

  public UUID produce(CustomerRequest data) {
    Tracking tracking = trackingService.initializeAndSave();
    UUID requestId = tracking.getRequestId();

    data.setRequestId(requestId);
    kafkaTemplate.send(TOPIC, data);

    return requestId;
  }
}
