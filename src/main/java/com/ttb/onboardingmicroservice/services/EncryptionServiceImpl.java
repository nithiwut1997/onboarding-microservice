package com.ttb.onboardingmicroservice.services;

import java.nio.charset.StandardCharsets;
import java.security.spec.KeySpec;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ttb.onboardingmicroservice.models.entities.Tracking;
import com.ttb.onboardingmicroservice.services.interfaces.EncryptionService;
import com.ttb.onboardingmicroservice.services.interfaces.FileManagementService;
import com.ttb.onboardingmicroservice.services.interfaces.TrackingService;

@Service
public class EncryptionServiceImpl implements EncryptionService {
  private static final String SECRET_KEY = "my_super_secret_key";
  private static final String SALT = "secret_salt";
  private IvParameterSpec ivspec;
  private Cipher cipher;
  private SecretKeySpec secretKey;

  @Autowired
  private FileManagementService fileManagementService;

  @Autowired
  private TrackingService trackingService;

  public EncryptionServiceImpl() {
    try {
      byte[] iv = new byte[16];
      ivspec = new IvParameterSpec(iv);

      SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
      KeySpec spec = new PBEKeySpec(SECRET_KEY.toCharArray(), SALT.getBytes(), 65536, 256);
      SecretKey temp = factory.generateSecret(spec);
      secretKey = new SecretKeySpec(temp.getEncoded(), "AES");
      cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
    } catch (Exception e) {
      System.out.println("Error to initialize encryption service: " + e.toString());
    }
  }

  @Override
  public void encrypt(String strToEncrypt, String imageUrl, Tracking tracking) {
    try {
      cipher.init(Cipher.ENCRYPT_MODE, secretKey, ivspec);
      byte[] outputBytes = cipher.doFinal(strToEncrypt.getBytes(StandardCharsets.UTF_8));

      fileManagementService.save(imageUrl, outputBytes, tracking);
    } catch (Exception exception) {
      trackingService.updateTracking(tracking, "Fail", exception.getMessage());
    }
  }

  @Override
  public String decrypt(String imageUrl) {
    try {
      cipher.init(Cipher.DECRYPT_MODE, secretKey, ivspec);
      byte[] inputBytes = fileManagementService.read(imageUrl);
      byte[] outputBytes = cipher.doFinal(inputBytes);

      return new String(outputBytes);
    } catch (Exception e) {
      System.out.println("Error while decrypting: " + e.toString());
    }
    return null;
  }
}
