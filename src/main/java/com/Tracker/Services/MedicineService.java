package com.Tracker.Services;

import com.Tracker.Entity.Medicine;

import java.util.List;

public interface MedicineService {

    Medicine addMedicine(Long userId, Medicine medicine);

    Medicine updateMedicine(Long medicineId, Medicine medicine);

    Medicine getMedicineById(Long medicineId);

    List<Medicine> getMedicinesByUser(Long userId);

    void deleteMedicine(Long medicineId,Long userId);
}
