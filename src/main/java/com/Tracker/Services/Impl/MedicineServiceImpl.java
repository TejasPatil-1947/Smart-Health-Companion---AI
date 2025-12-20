package com.Tracker.Services.Impl;

import com.Tracker.Entity.Alert;
import com.Tracker.Entity.Medicine;
import com.Tracker.Entity.User;
import com.Tracker.Exception.UserIdNotFoundException;
import com.Tracker.Repository.AlertRepository;
import com.Tracker.Repository.MedicineRepository;
import com.Tracker.Repository.UserRepository;
import com.Tracker.Services.AlertService;
import com.Tracker.Services.MedicineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class MedicineServiceImpl implements MedicineService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AlertService alertService;

    @Autowired
    private MedicineRepository medicineRepository;

    @Autowired
    private AlertRepository alertRepository;

    @Override
    public Medicine addMedicine(Long userId, Medicine medicine) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserIdNotFoundException("user with id not found " + userId));
        medicine.setUser(user);

        Medicine save = medicineRepository.save(medicine);



        LocalDateTime alertTime =
                LocalDateTime.of(LocalDate.now(), medicine.getTime())
                        .withSecond(0).withNano(0);


        if (alertTime.isBefore(LocalDateTime.now())) {
            alertTime = alertTime.plusDays(1);
        }
        
        Alert alert = new Alert();
        alert.setTime(alertTime);
        alert.setSent(false);
        alert.setUser(user);
        alert.setMessage("Time to take your medicine: "+medicine.getName()+"| Dose: "+medicine.getDose()+" | Scheduled at: "+medicine.getTime());
        alertRepository.save(alert);

        // create alert when medicine is created

        return save;
    }

    @Override
    public Medicine updateMedicine(Long medicineId, Medicine medicine) {
        Medicine medicine1 = medicineRepository.findById(medicineId).orElseThrow(() -> new RuntimeException("Medicine with id not found " + medicineId));
        medicine1.setDose(medicine.getDose());
        medicine1.setNote(medicine.getNote());
        medicine1.setName(medicine.getName());
        medicine1.setTime(medicine.getTime());

        return medicineRepository.save(medicine1);
    }

    @Override
    public Medicine getMedicineById(Long medicineId) {
        return medicineRepository.findById(medicineId).orElseThrow(() -> new RuntimeException("Medicine with id not found " + medicineId));
    }

    @Override
    public List<Medicine> getMedicinesByUser(Long userId) {
        List<Medicine> byUserId = medicineRepository.findByUserId(userId);
        System.out.println(byUserId);
        return byUserId;
    }

    @Override
    public void deleteMedicine(Long medicineId,Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserIdNotFoundException("user with id not found " + userId));
        Medicine medicine = medicineRepository.findById(medicineId).orElseThrow(() -> new RuntimeException("Medicine with id not found " + medicineId));
        medicineRepository.delete(medicine);
    }
}
