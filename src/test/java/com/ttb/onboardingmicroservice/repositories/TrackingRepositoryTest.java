package com.ttb.onboardingmicroservice.repositories;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.ttb.onboardingmicroservice.models.entities.Tracking;

@DataJpaTest
public class TrackingRepositoryTest {
  @Autowired
  TrackingRepository trackingRepository;

  @Test
  public void findById() {
    Tracking tracking = new Tracking();
    trackingRepository.save(tracking);

    UUID requestId = tracking.getRequestId();
    Optional<Tracking> result = trackingRepository.findById(requestId);
    assertTrue(result.isPresent());
  }
}
