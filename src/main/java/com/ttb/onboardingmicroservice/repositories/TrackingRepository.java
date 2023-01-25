package com.ttb.onboardingmicroservice.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ttb.onboardingmicroservice.models.entities.Tracking;

@Repository
public interface TrackingRepository extends JpaRepository<Tracking, UUID> {
  
}
