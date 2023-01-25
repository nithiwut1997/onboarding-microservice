package com.ttb.onboardingmicroservice.services.interfaces;

import java.util.UUID;

import com.ttb.onboardingmicroservice.models.entities.Tracking;

public interface TrackingService {
  Tracking initializeAndSave();

  Tracking findById(UUID requestId);

  void updateTracking(Tracking tracking);
}
