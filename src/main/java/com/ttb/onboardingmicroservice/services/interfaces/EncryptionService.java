package com.ttb.onboardingmicroservice.services.interfaces;

import com.ttb.onboardingmicroservice.models.entities.Tracking;

public interface EncryptionService {
  void encrypt(String strToEncrypt, String imageUrl, Tracking tracking);

  String decrypt(String imageUrl);
}
