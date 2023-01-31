package com.ttb.onboardingmicroservice.services;

import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ttb.onboardingmicroservice.models.entities.Tracking;
import com.ttb.onboardingmicroservice.models.exceptions.TrackingNotFoundException;
import com.ttb.onboardingmicroservice.repositories.TrackingRepository;
import com.ttb.onboardingmicroservice.services.interfaces.TrackingService;

@Service
public class TrackingServiceImpl implements TrackingService {
  @Autowired
  private TrackingRepository trackingRepository;

  @Override
  public Tracking initializeAndSave() {
    Tracking tracking = new Tracking("Pending", "");
    trackingRepository.save(tracking);
    return tracking;
  }

  @Override
  public Tracking findById(UUID requestId) {
    Optional<Tracking> result = trackingRepository.findById(requestId);

    if (!result.isPresent()) {
      throw new TrackingNotFoundException();
    }

    return result.get();
  }

  @Override
  public void updateTracking(Tracking tracking, String status, String reason) {
    tracking.setStatus(status);
    tracking.setReason(reason);
    trackingRepository.save(tracking);
  }

  @Override
  public void setTrackingRepository(TrackingRepository trackingRepository) {
    this.trackingRepository = trackingRepository;
  }
}
