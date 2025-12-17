package com.Tracker.Services;

import com.Tracker.Entity.Sleep;

import java.time.LocalDate;
import java.util.List;

public interface SleepService {
    Sleep addOrUpdateSleep(Long userId, double hours);

    Sleep getTodaySleep(Long userId);

    List<Sleep> getAllSleepsOfUser(Long userId);

    List<Sleep> getSleepBetweenDates(Long userId, LocalDate startDate, LocalDate endDate);
}
