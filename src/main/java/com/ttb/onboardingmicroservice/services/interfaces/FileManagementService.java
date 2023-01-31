package com.ttb.onboardingmicroservice.services.interfaces;

public interface FileManagementService {
  void save(String name, byte[] outputBytes);

  byte[] read(String name);
}
