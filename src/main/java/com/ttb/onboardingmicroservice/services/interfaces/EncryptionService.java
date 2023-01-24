package com.ttb.onboardingmicroservice.services.interfaces;

public interface EncryptionService {
  String encrypt(String strToEncrypt);

  String decrypt(String strToDecrypt);
}
