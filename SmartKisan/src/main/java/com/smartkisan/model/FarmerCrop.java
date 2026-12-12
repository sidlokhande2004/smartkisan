package com.smartkisan.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(
        name = "farmer_crops",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {
                                "farmer_profile_id",
                                "crop_id",
                                "season"
                        }
                )
        }
)
public class FarmerCrop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @JoinColumn(
            name = "farmer_profile_id",
            nullable = false
    )
    private FarmerProfile farmerProfile;

    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @JoinColumn(
            name = "crop_id",
            nullable = false
    )
    private Crop crop;

    @Column(
            name = "estimated_quantity",
            nullable = false,
            precision = 12,
            scale = 2
    )
    private BigDecimal estimatedQuantity;

    @Column(
            nullable = false,
            length = 20
    )
    private String unit;

    @Column(
            nullable = false,
            length = 50
    )
    private String season;

    public FarmerCrop() {
    }

    public Long getId() {
        return id;
    }

    public FarmerProfile getFarmerProfile() {
        return farmerProfile;
    }

    public Crop getCrop() {
        return crop;
    }

    public BigDecimal getEstimatedQuantity() {
        return estimatedQuantity;
    }

    public String getUnit() {
        return unit;
    }

    public String getSeason() {
        return season;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setFarmerProfile(
            FarmerProfile farmerProfile
    ) {
        this.farmerProfile = farmerProfile;
    }

    public void setCrop(Crop crop) {
        this.crop = crop;
    }

    public void setEstimatedQuantity(
            BigDecimal estimatedQuantity
    ) {
        this.estimatedQuantity = estimatedQuantity;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public void setSeason(String season) {
        this.season = season;
    }
}