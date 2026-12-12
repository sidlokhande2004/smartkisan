package com.smartkisan.controller;

import com.smartkisan.model.Booking;
import com.smartkisan.model.FarmerProfile;
import com.smartkisan.repository.ProcurementCentreRepository;
import com.smartkisan.repository.SlotRepository;
import com.smartkisan.service.BookingService;
import com.smartkisan.service.CropService;
import com.smartkisan.service.FarmerCropService;
import com.smartkisan.service.FarmerProfileService;

import jakarta.validation.Valid;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Controller
@RequestMapping("/farmer")
public class FarmerController {

    private final ProcurementCentreRepository centres;
    private final SlotRepository slots;
    private final BookingService bookings;
    private final FarmerProfileService profileService;
    private final CropService cropService;
    private final FarmerCropService farmerCropService;

    public FarmerController(
            ProcurementCentreRepository centres,
            SlotRepository slots,
            BookingService bookings,
            FarmerProfileService profileService,
            CropService cropService,
            FarmerCropService farmerCropService
    ) {
        this.centres = centres;
        this.slots = slots;
        this.bookings = bookings;
        this.profileService = profileService;
        this.cropService = cropService;
        this.farmerCropService = farmerCropService;
    }


    // ==========================================
    // DASHBOARD
    // ==========================================

    @GetMapping("/dashboard")
    public String dashboard(
            Authentication authentication,
            Model model
    ) {

        String email = authentication.getName();

        boolean profileComplete =
                profileService.isProfileComplete(email);

        boolean hasCrops = false;

        if (profileComplete) {
            hasCrops =
                    farmerCropService.hasRegisteredCrops(email);
        }

        model.addAttribute("profileComplete", profileComplete);
        model.addAttribute("hasCrops", hasCrops);

        model.addAttribute(
                "bookings",
                bookings.getBookings(email)
        );

        model.addAttribute(
                "centres",
                centres.findByActiveTrueOrderByNameAsc()
        );

        return "farmer/dashboard";
    }


    // ==========================================
    // FARMER PROFILE
    // ==========================================

    @GetMapping("/profile")
    public String showProfile(
            Authentication authentication,
            Model model
    ) {

        FarmerProfile profile =
                profileService.getOrCreateProfile(
                        authentication.getName()
                );

        model.addAttribute("profile", profile);

        return "farmer/profile";
    }


    @PostMapping("/profile")
    public String saveProfile(
            @Valid @ModelAttribute("profile")
            FarmerProfile profile,
            BindingResult result,
            Authentication authentication
    ) {

        if (result.hasErrors()) {
            return "farmer/profile";
        }

        profileService.saveProfile(
                authentication.getName(),
                profile
        );

        return "redirect:/farmer/dashboard?profileSaved=true";
    }


    // ==========================================
    // CROP MANAGEMENT
    // ==========================================

    @GetMapping("/crops")
    public String crops(
            Authentication authentication,
            Model model
    ) {

        String email = authentication.getName();

        if (!profileService.isProfileComplete(email)) {
            return "redirect:/farmer/profile?complete=true";
        }

        loadCropPageData(email, model);

        return "farmer/crops";
    }


    @PostMapping("/crops")
    public String addCrop(
            @RequestParam Long cropId,
            @RequestParam BigDecimal estimatedQuantity,
            @RequestParam String unit,
            @RequestParam String season,
            Authentication authentication,
            Model model
    ) {

        String email = authentication.getName();

        if (!profileService.isProfileComplete(email)) {
            return "redirect:/farmer/profile?complete=true";
        }

        try {

            farmerCropService.addCrop(
                    email,
                    cropId,
                    estimatedQuantity,
                    unit,
                    season
            );

            return "redirect:/farmer/crops?added=true";

        } catch (IllegalArgumentException e) {

            model.addAttribute("error", e.getMessage());

            loadCropPageData(email, model);

            return "farmer/crops";
        }
    }


    @PostMapping("/crops/{id}/delete")
    public String deleteCrop(
            @PathVariable Long id,
            Authentication authentication
    ) {

        try {

            farmerCropService.deleteCrop(
                    authentication.getName(),
                    id
            );

            return "redirect:/farmer/crops?deleted=true";

        } catch (IllegalArgumentException e) {

            return "redirect:/farmer/crops?error=true";
        }
    }


    // ==========================================
    // SLOT FINDING
    // ==========================================

    @GetMapping("/slots")
    public String slots(
            Authentication authentication,
            Model model
    ) {

        String email = authentication.getName();

        if (!profileService.isProfileComplete(email)) {
            return "redirect:/farmer/profile?complete=true";
        }

        if (!farmerCropService.hasRegisteredCrops(email)) {
            return "redirect:/farmer/crops?required=true";
        }

        loadSlotPageData(email, model);

        return "farmer/slots";
    }


    // ==========================================
    // CREATE BOOKING
    // ==========================================

    @PostMapping("/book")
    public String book(
            @RequestParam Long slotId,
            @RequestParam Long cropId,
            @RequestParam BigDecimal expectedQuantity,
            @RequestParam String quantityUnit,
            Authentication authentication,
            Model model
    ) {

        String email = authentication.getName();

        if (!profileService.isProfileComplete(email)) {
            return "redirect:/farmer/profile?complete=true";
        }

        if (!farmerCropService.hasRegisteredCrops(email)) {
            return "redirect:/farmer/crops?required=true";
        }

        try {

            Booking booking = bookings.createBooking(
                    email,
                    slotId,
                    cropId,
                    expectedQuantity,
                    quantityUnit
            );

            // After successful booking, directly open
            // the Digital Token / Booking Details page
            return "redirect:/farmer/bookings/" + booking.getId();

        } catch (IllegalArgumentException e) {

            model.addAttribute("error", e.getMessage());

            loadSlotPageData(email, model);

            return "farmer/slots";
        }
    }


    // ==========================================
    // BOOKING DETAILS + DIGITAL TOKEN PAGE
    // ==========================================

    @GetMapping("/bookings/{bookingId}")
    public String bookingDetails(
            @PathVariable Long bookingId,
            Authentication authentication,
            Model model
    ) {

        try {

            Booking booking =
                    bookings.getBookingDetails(
                            authentication.getName(),
                            bookingId
                    );

            model.addAttribute("booking", booking);

            return "farmer/booking-details";

        } catch (IllegalArgumentException e) {

            return "redirect:/farmer/dashboard";
        }
    }


    // ==========================================
    // LOAD SLOT PAGE DATA
    // ==========================================

    private void loadSlotPageData(
            String email,
            Model model
    ) {

        model.addAttribute(
                "slots",
                slots.findByDateGreaterThanEqualAndActiveTrueOrderByDateAscStartTimeAsc(
                        LocalDate.now()
                )
        );

        model.addAttribute(
                "farmerCrops",
                farmerCropService.getFarmerCrops(email)
        );
    }


    // ==========================================
    // LOAD CROP PAGE DATA
    // ==========================================

    private void loadCropPageData(
            String email,
            Model model
    ) {

        model.addAttribute(
                "crops",
                cropService.getAllCrops()
        );

        model.addAttribute(
                "farmerCrops",
                farmerCropService.getFarmerCrops(email)
        );
    }
}