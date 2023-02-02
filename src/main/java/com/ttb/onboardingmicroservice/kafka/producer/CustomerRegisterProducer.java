package com.ttb.onboardingmicroservice.kafka.producer;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.ttb.onboardingmicroservice.constants.Constants;
import com.ttb.onboardingmicroservice.models.entities.Tracking;
import com.ttb.onboardingmicroservice.models.requests.CustomerRequest;
import com.ttb.onboardingmicroservice.services.interfaces.TrackingService;

@Service
public class CustomerRegisterProducer {
  @Autowired
  private KafkaTemplate<String, CustomerRequest> kafkaTemplate;

  @Autowired
  private TrackingService trackingService;

  public UUID produce(CustomerRequest data) {
    Tracking tracking = trackingService.initializeAndSave();
    UUID requestId = tracking.getRequestId();

    data.setRequestId(requestId);

    try {
      kafkaTemplate.send(Constants.KAFKA_TOPIC, data);
    } catch (Exception exception) {
      trackingService.updateTracking(tracking, "Fail", exception.getMessage());
    }

    return requestId;
  }
}
