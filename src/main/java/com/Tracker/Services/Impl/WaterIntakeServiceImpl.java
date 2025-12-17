package com.Tracker.Services.Impl;

import com.Tracker.Entity.User;
import com.Tracker.Entity.WaterIntake;
import com.Tracker.Exception.UserIdNotFoundException;
import com.Tracker.Repository.UserRepository;
import com.Tracker.Repository.WaterIntakeRepository;
import com.Tracker.Services.WaterIntakeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class WaterIntakeServiceImpl implements WaterIntakeService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WaterIntakeRepository waterIntakeRepository;


    @Override
    public WaterIntake addOrUpdateWater(Long userId, int count) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserIdNotFoundException("User with id not found " + userId));
        LocalDate today = LocalDate.now();
        WaterIntake waterIntake = waterIntakeRepository.findByUserAndDate(user, today).orElse(new WaterIntake(null, 0, today, user));
        waterIntake.setCount(waterIntake.getCount() + count);
        return waterIntakeRepository.save(waterIntake);
    }

    @Override
    public WaterIntake getTodayWater(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserIdNotFoundException("User with id not found " + userId));
        return waterIntakeRepository.findByUserAndDate(user, LocalDate.now()).orElse(new WaterIntake(null, 0, LocalDate.now(), user));
    }

    @Override
    public List<WaterIntake> getWaterBetweenDates(Long userId, LocalDate startDate, LocalDate endDate) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserIdNotFoundException("User with id not found " + userId));
        return waterIntakeRepository.findByUserAndDateBetween(user,startDate,endDate);
    }

    @Override
    public WaterIntake resetTodayWater(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserIdNotFoundException("User with id not found " + userId));
        LocalDate today = LocalDate.now();
        WaterIntake byUserAndDate = waterIntakeRepository.findByUserAndDate(user, today).get();
        byUserAndDate.setCount(0);
        return waterIntakeRepository.save(byUserAndDate);
    }
}
