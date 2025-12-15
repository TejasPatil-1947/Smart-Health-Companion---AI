package com.Tracker.Services.Impl;

import com.Tracker.Entity.MedicationLog;
import com.Tracker.Entity.Medicine;
import com.Tracker.Entity.User;
import com.Tracker.Exception.MedicineNotFoundException;
import com.Tracker.Exception.UserIdNotFoundException;
import com.Tracker.Repository.MedicationLogRepository;
import com.Tracker.Repository.MedicineRepository;
import com.Tracker.Repository.UserRepository;
import com.Tracker.Services.MedicationLogService;
import com.Tracker.Services.MedicineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class MedicationLogServiceImpl implements MedicationLogService {


    @Autowired
    private MedicationLogRepository logRepository;

    @Autowired
    private MedicineRepository medicineRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public MedicationLog markAsTaken(Long userId, Long medicineId, LocalDate date) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserIdNotFoundException("User with id not found " + userId));
        Medicine medicine = medicineRepository.findById(medicineId).orElseThrow(() -> new MedicineNotFoundException("Medicine with id not found " + medicineId));
        // how to mark as take?
//        Optional<MedicationLog> byUserAndDateAndTakenFalse = logRepository.findByUserAndDateAndTakenFalse(user, date).orElseThrow(() -> new );
//        byUserAndDateAndTakenFalse.


        return null;
    }

    @Override
    public MedicationLog markAsMissed(Long userId, Long medicineId, LocalDate date) {
        return null;
    }

    @Override
    public MedicationLog getLogByDate(Long userId, Long medicineId, LocalDate date) {
        return null;
    }

    @Override
    public List<MedicationLog> getAllLogsByUser(Long userId) {
        return List.of();
    }

    @Override
    public List<MedicationLog> getLogsByUserAndMedicine(Long userId, Long medicineId) {
        return List.of();
    }

    @Override
    public List<MedicationLog> getLogsBetweenDates(Long userId, LocalDate startDate, LocalDate endDate) {
        return List.of();
    }
}
