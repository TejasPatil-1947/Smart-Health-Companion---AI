package com.Tracker.Controller;

import com.Tracker.Entity.Medicine;
import com.Tracker.Services.MedicineService;
import com.Tracker.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicine")
public class MedicineController {

    @Autowired
    private MedicineService medicineService;

    @Autowired
    private UserService userService;

    @PostMapping("/addMedicine/{userId}")
    public ResponseEntity<Medicine> addMedicine(@PathVariable Long userId, @RequestBody Medicine medicine){
        return new ResponseEntity<>(medicineService.addMedicine(userId,medicine), HttpStatus.CREATED);
    }


    @PutMapping("/updateMedicine/{medicineId}")
    public ResponseEntity<Medicine> updateMedicine(@PathVariable Long medicineId, @RequestBody Medicine medicine){
        return new ResponseEntity<>(medicineService.updateMedicine(medicineId,medicine), HttpStatus.OK);
    }

    @GetMapping("/getMedicineByMedicineId/{medicineId}")
    public ResponseEntity<Medicine> getById(@PathVariable Long medicineId){
        return new ResponseEntity<>(medicineService.getMedicineById(medicineId), HttpStatus.OK);
    }

    @GetMapping("/getMedicineByUserId/{userId}")
    public ResponseEntity<List<Medicine>> getMedicinesByUser(@PathVariable Long userId){
        return new ResponseEntity<>(medicineService.getMedicinesByUser(userId), HttpStatus.OK);
    }


    @DeleteMapping("/deleteMedicine/{userId}/{medicineId}")
    public ResponseEntity<?> getMedicinesByUser(@PathVariable Long userId,@PathVariable Long medicineId){
        medicineService.deleteMedicine(medicineId,userId);
        return new ResponseEntity<>("Medicine deleted successfully", HttpStatus.OK);
    }






}

