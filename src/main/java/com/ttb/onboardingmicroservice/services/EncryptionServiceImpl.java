package com.ttb.onboardingmicroservice.services;

import java.nio.charset.StandardCharsets;
import java.security.spec.KeySpec;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.stereotype.Service;

import com.ttb.onboardingmicroservice.services.interfaces.EncryptionService;

@Service
public class EncryptionServiceImpl implements EncryptionService {
  private static final String SECRET_KEY = "my_super_secret_key";
  private static final String SALT = "secret_salt";
  private IvParameterSpec ivspec;
  private Cipher cipher;
  private SecretKeySpec secretKey;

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
  public String encrypt(String strToEncrypt) {
    try {
      cipher.init(Cipher.ENCRYPT_MODE, secretKey, ivspec);
      return Base64.getEncoder()
        .encodeToString(cipher.doFinal(strToEncrypt.getBytes(StandardCharsets.UTF_8)));
    } catch (Exception e) {
      System.out.println("Error while encrypting: " + e.toString());
    }
    return null;
  }

  @Override
  public String decrypt(String strToDecrypt) {
    try {
      cipher.init(Cipher.DECRYPT_MODE, secretKey, ivspec);
      return new String(cipher.doFinal(Base64.getDecoder().decode(strToDecrypt)));
    } catch (Exception e) {
      System.out.println("Error while decrypting: " + e.toString());
    }
    return null;
  }
}
