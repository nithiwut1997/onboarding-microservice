package com.ttb.onboardingmicroservice.services.interfaces;

import java.util.UUID;

import com.ttb.onboardingmicroservice.models.entities.Tracking;
import com.ttb.onboardingmicroservice.repositories.TrackingRepository;

public interface TrackingService {
  Tracking initializeAndSave();

  Tracking findById(UUID requestId);

  void updateTracking(Tracking tracking, String status, String reason);

  void setTrackingRepository(TrackingRepository trackingRepository);
}
