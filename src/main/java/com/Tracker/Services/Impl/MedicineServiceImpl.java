package com.Tracker.Services.Impl;

import com.Tracker.Entity.Medicine;
import com.Tracker.Entity.User;
import com.Tracker.Exception.UserIdNotFoundException;
import com.Tracker.Repository.MedicineRepository;
import com.Tracker.Repository.UserRepository;
import com.Tracker.Services.MedicineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicineServiceImpl implements MedicineService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MedicineRepository medicineRepository;

    @Override
    public Medicine addMedicine(Long userId, Medicine medicine) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserIdNotFoundException("user with id not found " + userId));
        medicine.setUser(user);
        return medicineRepository.save(medicine);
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
