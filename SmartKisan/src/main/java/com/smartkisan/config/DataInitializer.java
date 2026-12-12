package com.smartkisan.config;

import com.smartkisan.model.Crop;
import com.smartkisan.model.ProcurementCentre;
import com.smartkisan.model.Slot;
import com.smartkisan.repository.CropRepository;
import com.smartkisan.repository.ProcurementCentreRepository;
import com.smartkisan.repository.SlotRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.LocalTime;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initializeData(
            CropRepository cropRepository,
            ProcurementCentreRepository centreRepository,
            SlotRepository slotRepository
    ) {

        return args -> {

            // ==========================================
            // 1. SEED MASTER CROPS
            // ==========================================

            if (cropRepository.count() == 0) {

                cropRepository.save(new Crop("Soybean", "Oilseed"));
                cropRepository.save(new Crop("Wheat", "Cereal"));
                cropRepository.save(new Crop("Paddy", "Cereal"));
                cropRepository.save(new Crop("Cotton", "Fibre"));
                cropRepository.save(new Crop("Tur", "Pulse"));
                cropRepository.save(new Crop("Maize", "Cereal"));
                cropRepository.save(new Crop("Gram", "Pulse"));
                cropRepository.save(new Crop("Groundnut", "Oilseed"));
            }


            // ==========================================
            // 2. SEED PROCUREMENT CENTRES
            // ==========================================

            if (centreRepository.count() == 0) {

                // ---------- CENTRE 1 ----------

                ProcurementCentre centre1 =
                        new ProcurementCentre();

                centre1.setName(
                        "Nagpur Agricultural Procurement Centre"
                );

                centre1.setVillage("Nagpur");
                centre1.setDistrict("Nagpur");

                // Daily procurement capacity
                centre1.setCapacityPerDay(200);

                // Maximum farmers allowed in queue
                centre1.setMaximumQueueCapacity(80);

                // Number of active procurement counters
                centre1.setActiveCounters(4);

                // Centre operating hours
                centre1.setOperatingStartTime(
                        LocalTime.of(9, 0)
                );

                centre1.setOperatingEndTime(
                        LocalTime.of(17, 0)
                );

                centre1.setActive(true);

                centreRepository.save(centre1);


                // ---------- CENTRE 2 ----------

                ProcurementCentre centre2 =
                        new ProcurementCentre();

                centre2.setName(
                        "Kalmeshwar Procurement Centre"
                );

                centre2.setVillage("Kalmeshwar");
                centre2.setDistrict("Nagpur");

                // Daily procurement capacity
                centre2.setCapacityPerDay(150);

                // Maximum farmers allowed in queue
                centre2.setMaximumQueueCapacity(60);

                // Number of active procurement counters
                centre2.setActiveCounters(3);

                // Centre operating hours
                centre2.setOperatingStartTime(
                        LocalTime.of(8, 30)
                );

                centre2.setOperatingEndTime(
                        LocalTime.of(16, 30)
                );

                centre2.setActive(true);

                centreRepository.save(centre2);
            }


            // ==========================================
            // 3. GET PROCUREMENT CENTRES
            // ==========================================

            ProcurementCentre centre1 = centreRepository
                    .findAll()
                    .stream()
                    .filter(ProcurementCentre::isActive)
                    .findFirst()
                    .orElse(null);


            // ==========================================
            // 4. SEED DEMO SLOTS
            // ==========================================

            if (slotRepository.count() == 0 && centre1 != null) {

                // ---------- DAY 1 ----------

                createSlot(
                        slotRepository,
                        centre1,
                        LocalDate.now().plusDays(1),
                        LocalTime.of(9, 0),
                        LocalTime.of(10, 0),
                        20
                );

                createSlot(
                        slotRepository,
                        centre1,
                        LocalDate.now().plusDays(1),
                        LocalTime.of(10, 0),
                        LocalTime.of(11, 0),
                        20
                );

                createSlot(
                        slotRepository,
                        centre1,
                        LocalDate.now().plusDays(1),
                        LocalTime.of(11, 0),
                        LocalTime.of(12, 0),
                        20
                );

                createSlot(
                        slotRepository,
                        centre1,
                        LocalDate.now().plusDays(1),
                        LocalTime.of(13, 0),
                        LocalTime.of(14, 0),
                        20
                );

                createSlot(
                        slotRepository,
                        centre1,
                        LocalDate.now().plusDays(1),
                        LocalTime.of(14, 0),
                        LocalTime.of(15, 0),
                        20
                );


                // ---------- DAY 2 ----------

                createSlot(
                        slotRepository,
                        centre1,
                        LocalDate.now().plusDays(2),
                        LocalTime.of(9, 0),
                        LocalTime.of(10, 0),
                        20
                );

                createSlot(
                        slotRepository,
                        centre1,
                        LocalDate.now().plusDays(2),
                        LocalTime.of(10, 0),
                        LocalTime.of(11, 0),
                        20
                );

                createSlot(
                        slotRepository,
                        centre1,
                        LocalDate.now().plusDays(2),
                        LocalTime.of(11, 0),
                        LocalTime.of(12, 0),
                        20
                );

                createSlot(
                        slotRepository,
                        centre1,
                        LocalDate.now().plusDays(2),
                        LocalTime.of(13, 0),
                        LocalTime.of(14, 0),
                        20
                );

                createSlot(
                        slotRepository,
                        centre1,
                        LocalDate.now().plusDays(2),
                        LocalTime.of(14, 0),
                        LocalTime.of(15, 0),
                        20
                );
            }
        };
    }


    // ==========================================
    // HELPER METHOD FOR CREATING SLOTS
    // ==========================================

    private void createSlot(
            SlotRepository slotRepository,
            ProcurementCentre centre,
            LocalDate date,
            LocalTime startTime,
            LocalTime endTime,
            int capacity
    ) {

        Slot slot = new Slot();

        slot.setCentre(centre);
        slot.setDate(date);
        slot.setStartTime(startTime);
        slot.setEndTime(endTime);
        slot.setCapacity(capacity);
        slot.setBookedCount(0);
        slot.setActive(true);

        slotRepository.save(slot);
    }
}