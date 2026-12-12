package com.smartkisan.repository;

import com.smartkisan.model.FarmerCrop;
import com.smartkisan.model.FarmerProfile;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FarmerCropRepository
        extends JpaRepository<FarmerCrop, Long> {

    @Query("""
            SELECT fc
            FROM FarmerCrop fc
            JOIN FETCH fc.crop
            WHERE fc.farmerProfile = :farmerProfile
            ORDER BY fc.id DESC
            """)
    List<FarmerCrop> findByFarmerProfileWithCropOrderByIdDesc(
            @Param("farmerProfile")
            FarmerProfile farmerProfile
    );

    boolean existsByFarmerProfile(
            FarmerProfile farmerProfile
    );

    boolean existsByFarmerProfileAndCropIdAndSeasonIgnoreCase(
            FarmerProfile farmerProfile,
            Long cropId,
            String season
    );

    long deleteByIdAndFarmerProfile(
            Long id,
            FarmerProfile farmerProfile
    );
}