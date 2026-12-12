package com.smartkisan.repository;

import com.smartkisan.model.Booking;
import com.smartkisan.model.ProcurementCentre;
import com.smartkisan.model.User;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BookingRepository
        extends JpaRepository<Booking, Long> {

    // ==========================================
    // GET ALL BOOKINGS OF A FARMER
    // ==========================================

    @EntityGraph(attributePaths = {
            "farmer",
            "centre",
            "slot",
            "slot.centre",
            "selectedCrop"
    })
    List<Booking> findByFarmerOrderByCreatedAtDesc(
            User farmer
    );


    // ==========================================
    // GET ONE BOOKING OF A PARTICULAR FARMER
    // Used for Booking Details page
    // ==========================================

    @EntityGraph(attributePaths = {
            "farmer",
            "centre",
            "slot",
            "slot.centre",
            "selectedCrop"
    })
    Optional<Booking> findByIdAndFarmer(
            Long id,
            User farmer
    );


    // ==========================================
    // BOOKINGS AT A CENTRE ON A SPECIFIC DATE
    // ==========================================

    long countByCentreAndSlot_Date(
            ProcurementCentre centre,
            LocalDate date
    );


    // ==========================================
    // BOOKINGS IN A SPECIFIC SLOT
    // ==========================================

    long countBySlotId(
            Long slotId
    );
}