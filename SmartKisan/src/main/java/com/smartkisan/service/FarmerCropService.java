package com.smartkisan.service;

import com.smartkisan.model.Crop;
import com.smartkisan.model.FarmerCrop;
import com.smartkisan.model.FarmerProfile;
import com.smartkisan.repository.CropRepository;
import com.smartkisan.repository.FarmerCropRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class FarmerCropService {

    private final FarmerCropRepository farmerCropRepository;
    private final CropRepository cropRepository;
    private final FarmerProfileService profileService;

    public FarmerCropService(
            FarmerCropRepository farmerCropRepository,
            CropRepository cropRepository,
            FarmerProfileService profileService
    ) {
        this.farmerCropRepository = farmerCropRepository;
        this.cropRepository = cropRepository;
        this.profileService = profileService;
    }

    @Transactional(readOnly = true)
    public List<FarmerCrop> getFarmerCrops(
            String email
    ) {

        FarmerProfile profile =
                getExistingProfile(email);

        return farmerCropRepository
                .findByFarmerProfileWithCropOrderByIdDesc(
                        profile
                );
    }

    @Transactional(readOnly = true)
    public boolean hasRegisteredCrops(
            String email
    ) {

        FarmerProfile profile =
                getExistingProfile(email);

        return farmerCropRepository
                .existsByFarmerProfile(profile);
    }

    @Transactional
    public FarmerCrop addCrop(
            String email,
            Long cropId,
            BigDecimal estimatedQuantity,
            String unit,
            String season
    ) {

        FarmerProfile profile =
                getExistingProfile(email);

        if (cropId == null) {
            throw new IllegalArgumentException(
                    "Please select a crop."
            );
        }

        Crop crop = cropRepository
                .findById(cropId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Selected crop was not found."
                        )
                );

        if (estimatedQuantity == null
                || estimatedQuantity.compareTo(
                BigDecimal.ZERO
        ) <= 0) {

            throw new IllegalArgumentException(
                    "Quantity must be greater than zero."
            );
        }

        if (estimatedQuantity.compareTo(
                new BigDecimal("100000")
        ) > 0) {

            throw new IllegalArgumentException(
                    "Quantity is too large."
            );
        }

        unit = clean(unit);
        season = clean(season);

        if (unit.isEmpty()) {
            throw new IllegalArgumentException(
                    "Please select a unit."
            );
        }

        if (season.isEmpty()) {
            throw new IllegalArgumentException(
                    "Please select a season."
            );
        }

        boolean alreadyExists =
                farmerCropRepository
                        .existsByFarmerProfileAndCropIdAndSeasonIgnoreCase(
                                profile,
                                cropId,
                                season
                        );

        if (alreadyExists) {
            throw new IllegalArgumentException(
                    "This crop is already registered for the selected season."
            );
        }

        FarmerCrop farmerCrop = new FarmerCrop();

        farmerCrop.setFarmerProfile(profile);
        farmerCrop.setCrop(crop);
        farmerCrop.setEstimatedQuantity(
                estimatedQuantity
        );
        farmerCrop.setUnit(unit);
        farmerCrop.setSeason(season);

        return farmerCropRepository.save(
                farmerCrop
        );
    }

    @Transactional
    public void deleteCrop(
            String email,
            Long farmerCropId
    ) {

        FarmerProfile profile =
                getExistingProfile(email);

        long deleted =
                farmerCropRepository
                        .deleteByIdAndFarmerProfile(
                                farmerCropId,
                                profile
                        );

        if (deleted == 0) {
            throw new IllegalArgumentException(
                    "Crop not found or you do not have permission to delete it."
            );
        }
    }

    private FarmerProfile getExistingProfile(
            String email
    ) {

        return profileService
                .getProfileByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Please complete your farmer profile first."
                        )
                );
    }

    private String clean(String value) {

        return value == null
                ? ""
                : value.trim();
    }
}