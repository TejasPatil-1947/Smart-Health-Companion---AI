package com.Tracker.Services.Impl;

import com.Tracker.Entity.User;
import com.Tracker.Entity.Vital;
import com.Tracker.Entity.VitalType;
import com.Tracker.Exception.UserIdNotFoundException;
import com.Tracker.Exception.VitalWithIdNotFoundException;
import com.Tracker.Repository.UserRepository;
import com.Tracker.Repository.VitalRepository;
import com.Tracker.Services.AlertService;
import com.Tracker.Services.VitalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class VitalServiceImpl implements VitalService {

    @Autowired
    private VitalRepository vitalRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AlertService alertService;


    @Override
    public Vital addVital(Long userId, VitalType type, double value1, double value2) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserIdNotFoundException("User with id not found " + userId));

        Vital vital = new Vital();
        vital.setType(type);
        vital.setValue1(value1);
        vital.setValue2(value2);
        vital.setTime(LocalDateTime.now());
        vital.setUser(user);

        Vital save = vitalRepository.save(vital);

        switch (type){

            case BP -> {
                if (value1 > 140 || value2 > 90) {
                    alertService.createAlert(
                            user.getId(),
                            "⚠ High BP detected. Please consult a doctor."
                    );
                }
            }
            case SUGAR -> {
                if (value1 > 200) {
                    alertService.createAlert(
                            user.getId(),
                            "Sugar level is very high!"
                    );
                }
            }
            case HEART_RATE -> {
                if (value1 > 120 || value1 < 50) {
                    alertService.createAlert(
                            user.getId(),
                            "❤ Abnormal heart rate detected."
                    );
                }
            }
        }



        return save;
    }

    @Override
    public List<Vital> getAllVitals(Long userId) {
        return vitalRepository.findByUserId(userId);
    }

    @Override
    public List<Vital> getVitalsByType(Long userId, VitalType type) {
        return vitalRepository.findByUserIdAndType(userId,type);
    }

    @Override
    public Vital getLatestVital(Long userId,VitalType vitalType) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserIdNotFoundException("User with id not found " + userId));
        return vitalRepository.findTopByUserIdAndTypeOrderByTimeDesc(userId,vitalType)
                .orElseThrow(() -> new VitalWithIdNotFoundException("Vital not found "))
                ;
    }

    @Override
    public List<Vital> getVitalsBetweenDates(Long userId, VitalType type, LocalDateTime start, LocalDateTime end) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserIdNotFoundException("User with id not found " + userId));
        return vitalRepository.findByUserIdAndTypeAndTimeBetween(userId,type,start,end);
    }

    @Override
    public void deleteVital(Long vitalId,Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserIdNotFoundException("User with id not found " + userId));
        vitalRepository.deleteById(vitalId);
    }

}
