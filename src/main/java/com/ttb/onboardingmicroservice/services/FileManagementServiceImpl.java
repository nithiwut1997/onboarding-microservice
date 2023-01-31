package com.ttb.onboardingmicroservice.services;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ttb.onboardingmicroservice.models.entities.Tracking;
import com.ttb.onboardingmicroservice.services.interfaces.FileManagementService;
import com.ttb.onboardingmicroservice.services.interfaces.TrackingService;

@Service
public class FileManagementServiceImpl implements FileManagementService {

  @Autowired
  private TrackingService trackingService;

  @Override
  public void save(String name, byte[] outputBytes, Tracking tracking) {
    try {
      FileOutputStream outputStream = new FileOutputStream(name);
      outputStream.write(outputBytes);
      outputStream.close();
    } catch (Exception exception) {
      trackingService.updateTracking(tracking, "fail", exception.getMessage());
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
    } catch (Exception exception) {
      exception.printStackTrace();
    }
    return null;
  }
}
