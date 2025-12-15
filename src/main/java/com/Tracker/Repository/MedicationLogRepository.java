package com.Tracker.Repository;

import com.Tracker.Entity.MedicationLog;
import com.Tracker.Entity.Medicine;
import com.Tracker.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface MedicationLogRepository extends JpaRepository<MedicationLog,Long> {

    Optional<MedicationLog> findByUserAndMedicineAndDate(User user, Medicine medicine, LocalDate date);

    Optional<MedicationLog> findByUserAndDateAndTakenFalse(User user,LocalDate date);
}
