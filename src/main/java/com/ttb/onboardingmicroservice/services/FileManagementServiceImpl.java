package com.ttb.onboardingmicroservice.services;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.springframework.stereotype.Service;

import com.ttb.onboardingmicroservice.services.interfaces.FileManagementService;

@Service
public class FileManagementServiceImpl implements FileManagementService {

  @Override
  public void save(String name, byte[] outputBytes) {
    try {
      FileOutputStream outputStream = new FileOutputStream(name);
      outputStream.write(outputBytes);
      outputStream.close();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  @Override
  public byte[] read(String name) {
    try {
      File file = new File(name);
      FileInputStream inputStream = new FileInputStream(file);
      byte[] inputBytes = new byte[(int) file.length()];
      inputStream.read(inputBytes);
      inputStream.close();

      return inputBytes;
    } catch (Exception e) {
      e.printStackTrace();
    }
    return null;
  }
}
