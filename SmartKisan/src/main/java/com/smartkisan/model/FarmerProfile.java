package com.smartkisan.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "farmer_profiles")
public class FarmerProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(
            name = "user_id",
            nullable = false,
            unique = true
    )
    private User user;

    @NotBlank(message = "Mobile number is required.")
    @Pattern(
            regexp = "^[6-9][0-9]{9}$",
            message = "Enter a valid 10-digit Indian mobile number."
    )
    @Column(
            name = "mobile_number",
            nullable = false,
            length = 10
    )
    private String mobileNumber;

    @NotBlank(message = "Village is required.")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String village;

    @NotBlank(message = "Taluka is required.")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String taluka;

    @NotBlank(message = "District is required.")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String district;

    @NotBlank(message = "State is required.")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String state;

    @Size(max = 100)
    @Column(
            name = "farmer_registration_number",
            length = 100
    )
    private String farmerRegistrationNumber;

    public FarmerProfile() {
    }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getVillage() {
        return village;
    }

    public String getTaluka() {
        return taluka;
    }

    public String getDistrict() {
        return district;
    }

    public String getState() {
        return state;
    }

    public String getFarmerRegistrationNumber() {
        return farmerRegistrationNumber;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public void setVillage(String village) {
        this.village = village;
    }

    public void setTaluka(String taluka) {
        this.taluka = taluka;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public void setState(String state) {
        this.state = state;
    }

    public void setFarmerRegistrationNumber(
            String farmerRegistrationNumber
    ) {
        this.farmerRegistrationNumber =
                farmerRegistrationNumber;
    }
}