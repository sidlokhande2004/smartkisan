package com.smartkisan.repository;

import com.smartkisan.model.Slot;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SlotRepository extends JpaRepository<Slot, Long> {

    @EntityGraph(attributePaths = {"centre"})
    List<Slot> findByDateGreaterThanEqualAndActiveTrueOrderByDateAscStartTimeAsc(
            LocalDate date
    );

    @EntityGraph(attributePaths = {"centre"})
    Optional<Slot> findByIdAndActiveTrue(Long id);
}