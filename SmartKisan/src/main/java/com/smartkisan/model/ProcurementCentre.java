package com.smartkisan.model;

import jakarta.persistence.*;

import java.time.LocalTime;

@Entity
@Table(name = "procurement_centres")
public class ProcurementCentre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    // ==========================================
    // BASIC CENTRE DETAILS
    // ==========================================

    @Column(nullable = false, length = 120)
    private String name;

    @Column(nullable = false, length = 120)
    private String village;

    @Column(nullable = false, length = 120)
    private String district;


    // ==========================================
    // CAPACITY RULES
    // ==========================================

    @Column(nullable = false)
    private int capacityPerDay;

    @Column(nullable = false)
    private int maximumQueueCapacity;

    @Column(nullable = false)
    private int activeCounters;


    // ==========================================
    // OPERATING HOURS
    // ==========================================

    @Column(nullable = false)
    private LocalTime operatingStartTime;

    @Column(nullable = false)
    private LocalTime operatingEndTime;


    // ==========================================
    // CENTRE STATUS
    // ==========================================

    @Column(nullable = false)
    private boolean active = true;


    // ==========================================
    // DEFAULT CONSTRUCTOR
    // ==========================================

    public ProcurementCentre() {
    }


    // ==========================================
    // EXISTING CONSTRUCTOR
    // Kept for compatibility with old code
    // ==========================================

    public ProcurementCentre(
            String name,
            String village,
            String district,
            int capacityPerDay,
            int activeCounters
    ) {
        this.name = name;
        this.village = village;
        this.district = district;
        this.capacityPerDay = capacityPerDay;
        this.activeCounters = activeCounters;

        // Safe default values
        this.maximumQueueCapacity = capacityPerDay;
        this.operatingStartTime = LocalTime.of(9, 0);
        this.operatingEndTime = LocalTime.of(17, 0);
    }


    // ==========================================
    // FULL CONSTRUCTOR
    // ==========================================

    public ProcurementCentre(
            String name,
            String village,
            String district,
            int capacityPerDay,
            int maximumQueueCapacity,
            int activeCounters,
            LocalTime operatingStartTime,
            LocalTime operatingEndTime
    ) {
        this.name = name;
        this.village = village;
        this.district = district;
        this.capacityPerDay = capacityPerDay;
        this.maximumQueueCapacity = maximumQueueCapacity;
        this.activeCounters = activeCounters;
        this.operatingStartTime = operatingStartTime;
        this.operatingEndTime = operatingEndTime;
    }


    // ==========================================
    // GETTERS
    // ==========================================

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getVillage() {
        return village;
    }

    public String getDistrict() {
        return district;
    }

    public int getCapacityPerDay() {
        return capacityPerDay;
    }

    public int getMaximumQueueCapacity() {
        return maximumQueueCapacity;
    }

    public int getActiveCounters() {
        return activeCounters;
    }

    public LocalTime getOperatingStartTime() {
        return operatingStartTime;
    }

    public LocalTime getOperatingEndTime() {
        return operatingEndTime;
    }

    public boolean isActive() {
        return active;
    }


    // ==========================================
    // SETTERS
    // ==========================================

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setVillage(String village) {
        this.village = village;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public void setCapacityPerDay(int capacityPerDay) {
        this.capacityPerDay = capacityPerDay;
    }

    public void setMaximumQueueCapacity(
            int maximumQueueCapacity
    ) {
        this.maximumQueueCapacity = maximumQueueCapacity;
    }

    public void setActiveCounters(int activeCounters) {
        this.activeCounters = activeCounters;
    }

    public void setOperatingStartTime(
            LocalTime operatingStartTime
    ) {
        this.operatingStartTime = operatingStartTime;
    }

    public void setOperatingEndTime(
            LocalTime operatingEndTime
    ) {
        this.operatingEndTime = operatingEndTime;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}