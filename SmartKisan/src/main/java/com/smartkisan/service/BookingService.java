package com.smartkisan.service;

import com.smartkisan.model.Booking;
import com.smartkisan.model.Crop;
import com.smartkisan.model.FarmerCrop;
import com.smartkisan.model.FarmerProfile;
import com.smartkisan.model.ProcurementCentre;
import com.smartkisan.model.Slot;
import com.smartkisan.model.User;

import com.smartkisan.repository.BookingRepository;
import com.smartkisan.repository.FarmerCropRepository;
import com.smartkisan.repository.FarmerProfileRepository;
import com.smartkisan.repository.SlotRepository;
import com.smartkisan.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@Service
public class BookingService {

    private static final int AVG_PROCESSING_MINUTES = 8;

    private final BookingRepository bookings;
    private final SlotRepository slots;
    private final UserRepository users;
    private final FarmerProfileRepository farmerProfiles;
    private final FarmerCropRepository farmerCrops;

    public BookingService(
            BookingRepository bookings,
            SlotRepository slots,
            UserRepository users,
            FarmerProfileRepository farmerProfiles,
            FarmerCropRepository farmerCrops
    ) {
        this.bookings = bookings;
        this.slots = slots;
        this.users = users;
        this.farmerProfiles = farmerProfiles;
        this.farmerCrops = farmerCrops;
    }

    // ==========================================
    // CREATE BOOKING
    // ==========================================

    @Transactional
    public Booking createBooking(
            String email,
            Long slotId,
            Long cropId,
            BigDecimal expectedQuantity,
            String quantityUnit
    ) {

        User farmer = users.findByEmailIgnoreCase(email)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Farmer account not found."
                        )
                );

        FarmerProfile profile = farmerProfiles.findByUser(farmer)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Please complete your farmer profile before booking a slot."
                        )
                );

        if (expectedQuantity == null
                || expectedQuantity.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                    "Expected quantity must be greater than zero."
            );
        }

        if (quantityUnit == null || quantityUnit.isBlank()) {

            throw new IllegalArgumentException(
                    "Please select a quantity unit."
            );
        }

        List<FarmerCrop> registeredCrops =
                farmerCrops.findByFarmerProfileWithCropOrderByIdDesc(profile);

        FarmerCrop selectedFarmerCrop = registeredCrops.stream()
                .filter(farmerCrop ->
                        farmerCrop.getCrop().getId().equals(cropId)
                )
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Selected crop is not registered in your crop details."
                        )
                );

        Crop selectedCrop = selectedFarmerCrop.getCrop();

        Slot slot = slots.findByIdAndActiveTrue(slotId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Selected slot is not available."
                        )
                );

        ProcurementCentre centre = slot.getCentre();

        if (!centre.isActive()) {

            throw new IllegalArgumentException(
                    "This procurement centre is currently unavailable."
            );
        }

        LocalTime slotStartTime = slot.getStartTime();
        LocalTime slotEndTime = slot.getEndTime();

        LocalTime operatingStartTime =
                centre.getOperatingStartTime();

        LocalTime operatingEndTime =
                centre.getOperatingEndTime();

        if (slotStartTime.isBefore(operatingStartTime)
                || slotEndTime.isAfter(operatingEndTime)) {

            throw new IllegalArgumentException(
                    "This slot falls outside the procurement centre operating hours."
            );
        }

        long dailyBookingCount =
                bookings.countByCentreAndSlot_Date(
                        centre,
                        slot.getDate()
                );

        if (dailyBookingCount >= centre.getCapacityPerDay()) {

            throw new IllegalArgumentException(
                    "This procurement centre has reached its maximum capacity for the selected day."
            );
        }

        long currentQueueCount =
                bookings.countBySlotId(slot.getId());

        if (currentQueueCount >= centre.getMaximumQueueCapacity()) {

            throw new IllegalArgumentException(
                    "The maximum queue capacity has been reached. Please choose another slot."
            );
        }

        if (slot.getBookedCount() >= slot.getCapacity()) {

            throw new IllegalArgumentException(
                    "This slot is full. Please choose another slot."
            );
        }

        int queuePosition = (int) currentQueueCount + 1;

        int activeCounters =
                Math.max(1, centre.getActiveCounters());

        int estimatedWaitMinutes =
                (int) Math.ceil(
                        (double) (queuePosition - 1)
                                * AVG_PROCESSING_MINUTES
                                / activeCounters
                );

        String token =
                "SK-"
                        + centre.getId()
                        + "-"
                        + UUID.randomUUID()
                        .toString()
                        .substring(0, 6)
                        .toUpperCase();

        Booking booking = new Booking(
                farmer,
                centre,
                slot,
                selectedCrop,
                expectedQuantity,
                quantityUnit,
                token,
                queuePosition,
                estimatedWaitMinutes
        );

        slot.setBookedCount(slot.getBookedCount() + 1);

        slots.save(slot);

        return bookings.save(booking);
    }

    // ==========================================
    // GET ALL BOOKINGS OF FARMER
    // ==========================================

    @Transactional(readOnly = true)
    public List<Booking> getBookings(String email) {

        User farmer = users.findByEmailIgnoreCase(email)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Farmer account not found."
                        )
                );

        return bookings.findByFarmerOrderByCreatedAtDesc(farmer);
    }

    // ==========================================
    // GET ONE BOOKING DETAILS
    // ==========================================

    @Transactional(readOnly = true)
    public Booking getBookingDetails(
            String email,
            Long bookingId
    ) {

        User farmer = users.findByEmailIgnoreCase(email)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Farmer account not found."
                        )
                );

        return bookings.findByIdAndFarmer(
                        bookingId,
                        farmer
                )
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Booking not found."
                        )
                );
    }

}