package com.Tracker.Controller;

import com.Tracker.Entity.MedicationLog;
import com.Tracker.Services.MedicationLogService;
import com.Tracker.Services.MedicineService;
import com.Tracker.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/log")
public class MedicationLogController {

    @Autowired
    private MedicationLogService medicationLogService;

    @Autowired
    private MedicineService medicineService;


    @PostMapping("/markAsTaken/{userId}/{medicineId}/log")
    public ResponseEntity<MedicationLog> markAsTaken(@PathVariable Long userId, @PathVariable Long medicineId,  @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date){
        return new ResponseEntity<>(medicationLogService.markAsTaken(userId,medicineId,date), HttpStatus.OK);
    }

    @PostMapping("/markAsMissed/{userId}/{medicineId}/log")
    public ResponseEntity<MedicationLog> markAsMissed(@PathVariable Long userId, @PathVariable Long medicineId,  @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date){
        return new ResponseEntity<>(medicationLogService.markAsMissed(userId,medicineId,date),HttpStatus.OK);
    }

    @GetMapping("/date/{userId}/{medicineId}/log")
    public ResponseEntity<MedicationLog> getLogByDate(@PathVariable Long userId, @PathVariable Long medicineId,  @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date){
        return new ResponseEntity<>(medicationLogService.getLogByDate(userId,medicineId,date),HttpStatus.OK);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<MedicationLog>> getAllLogByUser(@PathVariable Long userId){
        return new ResponseEntity<>(medicationLogService.getAllLogsByUser(userId),HttpStatus.OK);
    }

    @GetMapping("/user/{userId}/medicine/{medicineId}")
    public ResponseEntity<List<MedicationLog>> getLogsByUserAndMedicine(@PathVariable Long userId,@PathVariable Long medicineId){
        return new ResponseEntity<>(medicationLogService.getLogsByUserAndMedicine(userId,medicineId),HttpStatus.OK);
    }

    @GetMapping("/user/{userId}/medicine/{medicineId}/date")
    public ResponseEntity<List<MedicationLog>> getLogsBetweenDates(@PathVariable Long userId,
                                                                   @PathVariable Long medicineId,
                                                                   @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
                                                                   @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate){
        return new ResponseEntity<>(medicationLogService.getLogsBetweenDates(userId,medicineId,startDate,endDate),HttpStatus.OK);
    }


}
