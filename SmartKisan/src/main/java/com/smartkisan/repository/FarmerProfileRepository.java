package com.smartkisan.repository;

import com.smartkisan.model.FarmerProfile;
import com.smartkisan.model.User;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FarmerProfileRepository
        extends JpaRepository<FarmerProfile, Long> {

    Optional<FarmerProfile> findByUser(User user);

    Optional<FarmerProfile> findByUserId(Long userId);

    boolean existsByUserId(Long userId);
}