package com.Tracker.Repository;

import com.Tracker.Entity.MedicationLog;
import com.Tracker.Entity.Medicine;
import com.Tracker.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface MedicationLogRepository extends JpaRepository<MedicationLog,Long> {

    Optional<MedicationLog> findByUserAndMedicineAndDate(User user, Medicine medicine, LocalDate date);

    Optional<MedicationLog> findByUserAndDateAndTakenFalse(User user,LocalDate date);

    Optional<MedicationLog> findByDate(LocalDate date);

    List<MedicationLog> findByUser(User user);

    List<MedicationLog> findByUserAndMedicine(User user,Medicine medicine);

    List<MedicationLog> findByUserIdAndMedicineId(Long userId, Long medicineId);

    List<MedicationLog> findByUserIdAndMedicineIdAndDateBetween(
            Long userId,
            Long medicineId,
            LocalDate startDate,
            LocalDate endDate
    );
}
