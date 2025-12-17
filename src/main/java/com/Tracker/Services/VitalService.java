package com.Tracker.Services;

import com.Tracker.Entity.Vital;
import com.Tracker.Entity.VitalType;

import java.time.LocalDateTime;
import java.util.List;

public interface VitalService {


    Vital addVital(Long userId, VitalType type, double value1, double value2);

    // GET ALL
    List<Vital> getAllVitals(Long userId);

    // GET BY TYPE
    List<Vital> getVitalsByType(Long userId, VitalType type);

    // GET LATEST (Dashboard)
    Vital getLatestVital(Long userId, VitalType type);

    // GET BETWEEN DATES (Charts)
    List<Vital> getVitalsBetweenDates(
            Long userId,
            VitalType type,
            LocalDateTime start,
            LocalDateTime end
    );

    // DELETE
    void deleteVital(Long vitalId,Long userId);
}
