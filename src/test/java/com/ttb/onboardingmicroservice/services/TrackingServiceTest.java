package com.ttb.onboardingmicroservice.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import com.ttb.onboardingmicroservice.models.entities.Tracking;
import com.ttb.onboardingmicroservice.repositories.TrackingRepository;
import com.ttb.onboardingmicroservice.services.interfaces.TrackingService;

@ExtendWith(SpringExtension.class)
public class TrackingServiceTest {
  @MockBean
  private TrackingRepository trackingRepository;

  @Test
  public void initializeAndSave() {
    Tracking tracking = new Tracking("Pending", "");
    when(trackingRepository.save(any(Tracking.class))).thenReturn(tracking);
    UUID requestId = tracking.getRequestId();

    TrackingService trackingService = new TrackingServiceImpl();
    trackingService.setTrackingRepository(trackingRepository);
    Tracking matchedTracking = trackingService.initializeAndSave();
    assertEquals(requestId, matchedTracking.getRequestId());
  }
}
