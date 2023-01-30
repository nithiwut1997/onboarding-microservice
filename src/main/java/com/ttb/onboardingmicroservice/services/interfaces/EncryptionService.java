package com.ttb.onboardingmicroservice.services.interfaces;

public interface EncryptionService {
  void encrypt(String strToEncrypt, String imageUrl);

  String decrypt(String imageUrl);
}
