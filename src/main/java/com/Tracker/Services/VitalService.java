package com.Tracker.Services;

import com.Tracker.Entity.Vital;

import java.util.List;

public interface VitalService {



    Vital addVital(Long userId, Vital vital);

    Vital updateVital(Long vitalId, Vital vital);

    Vital getVitalById(Long vitalId);

    List<Vital> getVitalsByUser(Long userId);

    List<Vital> getVitalsByUserAndType(Long userId, String type);

    void deleteVital(Long vitalId);
}
