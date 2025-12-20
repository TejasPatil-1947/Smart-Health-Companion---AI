package com.Tracker.Services.Impl;

import com.Tracker.Entity.Sleep;
import com.Tracker.Entity.User;
import com.Tracker.Exception.SleepNotFoundException;
import com.Tracker.Exception.UserIdNotFoundException;
import com.Tracker.Repository.SleepRepository;
import com.Tracker.Repository.UserRepository;
import com.Tracker.Services.SleepService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SleepServiceImpl implements SleepService {

    @Autowired
    private SleepRepository sleepRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Sleep addOrUpdateSleep(Long userId, double hours) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserIdNotFoundException("User with id not found " + userId));
        Sleep sleep = sleepRepository.findByUserAndDate(user, LocalDate.now()).orElse(new Sleep(null, hours, LocalDate.now(), user));
        sleep.setHours(hours);
        return sleepRepository.save(sleep);
    }

    // provide body for below methods
    @Override
    public Sleep getTodaySleep(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserIdNotFoundException("user with id not found " + userId));
        return sleepRepository.findByUserAndDate(user, LocalDate.now()).orElse(new Sleep(null, 0, LocalDate.now(), user));
    }

    @Override
    public List<Sleep> getAllSleepsOfUser(Long userId) {
        return sleepRepository.findByUserId(userId).orElseThrow(() -> new SleepNotFoundException("Sleep with user id not found " + userId));
    }

    @Override
    public List<Sleep> getSleepBetweenDates(Long userId, LocalDate startDate, LocalDate endDate) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserIdNotFoundException("user with id not found " + userId));
        return sleepRepository.findByUserAndDateBetween(user,startDate,endDate).orElseThrow(() -> new SleepNotFoundException("Sleep not found between dates"));
    }
}
