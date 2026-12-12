package com.smartkisan.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "bookings",
        uniqueConstraints = @UniqueConstraint(columnNames = {"token"})
)
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    // ==========================================
    // FARMER
    // ==========================================

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "farmer_id", nullable = false)
    private User farmer;


    // ==========================================
    // PROCUREMENT CENTRE
    // ==========================================

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "centre_id", nullable = false)
    private ProcurementCentre centre;


    // ==========================================
    // SELECTED SLOT
    // ==========================================

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "slot_id", nullable = false)
    private Slot slot;


    // ==========================================
    // SELECTED CROP
    // ==========================================

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "crop_id", nullable = false)
    private Crop selectedCrop;


    // ==========================================
    // EXPECTED QUANTITY
    // ==========================================

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal expectedQuantity;


    // Examples:
    // Quintal
    // Kg
    // Ton

    @Column(nullable = false, length = 20)
    private String quantityUnit;


    // ==========================================
    // DIGITAL TOKEN
    // ==========================================

    @Column(nullable = false, unique = true, length = 30)
    private String token;


    // ==========================================
    // BOOKING STATUS
    // Existing field retained for compatibility
    // ==========================================

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private BookingStatus status = BookingStatus.BOOKED;


    // ==========================================
    // QUEUE DETAILS
    // ==========================================

    @Column(nullable = false)
    private int queuePosition;


    @Column(nullable = false)
    private int estimatedWaitMinutes;


    // ==========================================
    // CREATION TIME
    // ==========================================

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();


    // ==========================================
    // DEFAULT CONSTRUCTOR
    // ==========================================

    public Booking() {
    }


    // ==========================================
    // CONSTRUCTOR
    // ==========================================

    public Booking(
            User farmer,
            ProcurementCentre centre,
            Slot slot,
            Crop selectedCrop,
            BigDecimal expectedQuantity,
            String quantityUnit,
            String token,
            int queuePosition,
            int estimatedWaitMinutes
    ) {

        this.farmer = farmer;
        this.centre = centre;
        this.slot = slot;
        this.selectedCrop = selectedCrop;
        this.expectedQuantity = expectedQuantity;
        this.quantityUnit = quantityUnit;
        this.token = token;
        this.queuePosition = queuePosition;
        this.estimatedWaitMinutes = estimatedWaitMinutes;
    }


    // ==========================================
    // GETTERS
    // ==========================================

    public Long getId() {
        return id;
    }

    public User getFarmer() {
        return farmer;
    }

    public ProcurementCentre getCentre() {
        return centre;
    }

    public Slot getSlot() {
        return slot;
    }

    public Crop getSelectedCrop() {
        return selectedCrop;
    }

    public BigDecimal getExpectedQuantity() {
        return expectedQuantity;
    }

    public String getQuantityUnit() {
        return quantityUnit;
    }

    public String getToken() {
        return token;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public int getQueuePosition() {
        return queuePosition;
    }

    public int getEstimatedWaitMinutes() {
        return estimatedWaitMinutes;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }


    // ==========================================
    // SETTERS
    // ==========================================

    public void setFarmer(User farmer) {
        this.farmer = farmer;
    }

    public void setCentre(ProcurementCentre centre) {
        this.centre = centre;
    }

    public void setSlot(Slot slot) {
        this.slot = slot;
    }

    public void setSelectedCrop(Crop selectedCrop) {
        this.selectedCrop = selectedCrop;
    }

    public void setExpectedQuantity(BigDecimal expectedQuantity) {
        this.expectedQuantity = expectedQuantity;
    }

    public void setQuantityUnit(String quantityUnit) {
        this.quantityUnit = quantityUnit;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public void setQueuePosition(int queuePosition) {
        this.queuePosition = queuePosition;
    }

    public void setEstimatedWaitMinutes(int estimatedWaitMinutes) {
        this.estimatedWaitMinutes = estimatedWaitMinutes;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}