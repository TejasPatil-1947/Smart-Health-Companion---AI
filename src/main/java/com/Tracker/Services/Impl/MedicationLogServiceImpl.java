package com.Tracker.Services.Impl;

import com.Tracker.Entity.MedicationLog;
import com.Tracker.Entity.Medicine;
import com.Tracker.Entity.User;
import com.Tracker.Exception.LogNotFoundException;
import com.Tracker.Exception.MedicineNotFoundException;
import com.Tracker.Exception.UserIdNotFoundException;
import com.Tracker.Repository.MedicationLogRepository;
import com.Tracker.Repository.MedicineRepository;
import com.Tracker.Repository.UserRepository;
import com.Tracker.Services.MedicationLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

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

        MedicationLog log = logRepository.findByUserAndMedicineAndDate(user,medicine,date).orElse(new MedicationLog());
        log.setUser(user);
        log.setMedicine(medicine);
        log.setDate(date);
        log.setTaken(true);
        return logRepository.save(log);
    }

    @Override
    public MedicationLog markAsMissed(Long userId, Long medicineId, LocalDate date) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserIdNotFoundException("User with id not found " + userId));
        Medicine medicine = medicineRepository.findById(medicineId).orElseThrow(() -> new MedicineNotFoundException("Medicine with id not found " + medicineId));

        MedicationLog log = logRepository.findByUserAndMedicineAndDate(user,medicine,date).orElse(new MedicationLog());
        log.setUser(user);
        log.setDate(date);
        log.setMedicine(medicine);
        log.setTaken(false);

        return logRepository.save(log);
    }

    @Override
    public MedicationLog getLogByDate(Long userId, Long medicineId, LocalDate date) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserIdNotFoundException("User with id not found " + userId));
        Medicine medicine = medicineRepository.findById(medicineId).orElseThrow(() -> new MedicineNotFoundException("Medicine with id not found " + medicineId));
        return logRepository.findByDate(date).orElseThrow(() -> new LogNotFoundException("log not found with data " + date));
    }

    @Override
    public List<MedicationLog> getAllLogsByUser(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserIdNotFoundException("No user found with id " + userId));
        return logRepository.findByUser(user);
    }

    @Override
    public List<MedicationLog> getLogsByUserAndMedicine(Long userId, Long medicineId) {
        return logRepository.findByUserIdAndMedicineId(userId,medicineId);
    }

    @Override
    public List<MedicationLog> getLogsBetweenDates(Long userId, Long medicineId,LocalDate startDate, LocalDate endDate) {
        return logRepository.findByUserIdAndMedicineIdAndDateBetween(userId,medicineId,startDate,endDate);
    }
}
