package com.smartkisan.repository;
import com.smartkisan.model.ProcurementCentre;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ProcurementCentreRepository extends JpaRepository<ProcurementCentre,Long>{
    List<ProcurementCentre> findByActiveTrueOrderByNameAsc();
}
