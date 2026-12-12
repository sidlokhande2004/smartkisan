package com.smartkisan.service;

import com.smartkisan.model.FarmerProfile;
import com.smartkisan.model.User;
import com.smartkisan.repository.FarmerProfileRepository;
import com.smartkisan.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class FarmerProfileService {

    private final FarmerProfileRepository profileRepository;
    private final UserRepository userRepository;

    public FarmerProfileService(
            FarmerProfileRepository profileRepository,
            UserRepository userRepository
    ) {
        this.profileRepository = profileRepository;
        this.userRepository = userRepository;
    }

    public Optional<FarmerProfile> getProfileByEmail(
            String email
    ) {
        User user = getUserByEmail(email);

        return profileRepository.findByUser(user);
    }

    public FarmerProfile getOrCreateProfile(
            String email
    ) {
        User user = getUserByEmail(email);

        return profileRepository
                .findByUser(user)
                .orElseGet(() -> {
                    FarmerProfile profile =
                            new FarmerProfile();

                    profile.setUser(user);

                    return profile;
                });
    }

    @Transactional
    public FarmerProfile saveProfile(
            String email,
            FarmerProfile profileData
    ) {
        User user = getUserByEmail(email);

        FarmerProfile profile =
                profileRepository
                        .findByUser(user)
                        .orElse(new FarmerProfile());

        profile.setUser(user);

        profile.setMobileNumber(
                clean(profileData.getMobileNumber())
        );

        profile.setVillage(
                clean(profileData.getVillage())
        );

        profile.setTaluka(
                clean(profileData.getTaluka())
        );

        profile.setDistrict(
                clean(profileData.getDistrict())
        );

        profile.setState(
                clean(profileData.getState())
        );

        profile.setFarmerRegistrationNumber(
                cleanNullable(
                        profileData.getFarmerRegistrationNumber()
                )
        );

        return profileRepository.save(profile);
    }

    public boolean isProfileComplete(String email) {

        Optional<FarmerProfile> optionalProfile =
                getProfileByEmail(email);

        if (optionalProfile.isEmpty()) {
            return false;
        }

        FarmerProfile profile =
                optionalProfile.get();

        return hasText(profile.getMobileNumber())
                && hasText(profile.getVillage())
                && hasText(profile.getTaluka())
                && hasText(profile.getDistrict())
                && hasText(profile.getState());
    }

    private User getUserByEmail(String email) {

        return userRepository
                .findByEmailIgnoreCase(email)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Farmer account not found."
                        )
                );
    }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }

    private String cleanNullable(String value) {

        if (value == null || value.trim().isEmpty()) {
            return null;
        }

        return value.trim();
    }

    private boolean hasText(String value) {
        return value != null && !value.trim().isEmpty();
    }
}