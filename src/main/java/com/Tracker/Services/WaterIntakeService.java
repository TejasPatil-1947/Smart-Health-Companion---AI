package com.Tracker.Services;

import com.Tracker.Entity.WaterIntake;

import java.time.LocalDate;
import java.util.List;

public interface WaterIntakeService {

    WaterIntake addOrUpdateWater(Long userId, int count);

    WaterIntake getTodayWater(Long userId);

    List<WaterIntake> getWaterBetweenDates(Long userId, LocalDate startDate, LocalDate endDate);

    WaterIntake resetTodayWater(Long userId);
}
