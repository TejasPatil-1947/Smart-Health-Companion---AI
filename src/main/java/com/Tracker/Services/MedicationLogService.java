package com.Tracker.Services;

import com.Tracker.Entity.MedicationLog;

import java.time.LocalDate;
import java.util.List;

public interface MedicationLogService {

    MedicationLog markAsTaken(Long userId, Long medicineId, LocalDate date);

    MedicationLog markAsMissed(Long userId, Long medicineId, LocalDate date);

    // Get log for a specific day
    MedicationLog getLogByDate(Long userId, Long medicineId, LocalDate date);

    // Get all logs of a user
    List<MedicationLog> getAllLogsByUser(Long userId);

    // Get all logs of a medicine for a user
    List<MedicationLog> getLogsByUserAndMedicine(Long userId, Long medicineId);

    // Get logs within a date range
    List<MedicationLog> getLogsBetweenDates(
            Long userId,
            Long medicineId,
            LocalDate startDate,
            LocalDate endDate
    );
}
