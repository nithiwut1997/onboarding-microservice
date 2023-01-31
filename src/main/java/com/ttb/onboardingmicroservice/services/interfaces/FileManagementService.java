package com.ttb.onboardingmicroservice.services.interfaces;

import com.ttb.onboardingmicroservice.models.entities.Tracking;

public interface FileManagementService {
  void save(String name, byte[] outputBytes, Tracking tracking);

  byte[] read(String name);
}
