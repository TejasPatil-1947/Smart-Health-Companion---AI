package com.Tracker.Controller;

import com.Tracker.Entity.Vital;
import com.Tracker.Entity.VitalType;
import com.Tracker.Services.VitalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/vital")
public class VitalController {

    @Autowired
    private VitalService vitalService;

    @PostMapping("/user/{userId}")
    public ResponseEntity<Vital> addUserVital(
            @PathVariable Long userId,
            @RequestParam VitalType type,
            @RequestParam double value1,
            @RequestParam(required = false, defaultValue = "0") double value2) {

        return new ResponseEntity<>(
                vitalService.addVital(userId, type, value1, value2),
                HttpStatus.CREATED
        );
    }


    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Vital>> getVitalsByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(vitalService.getAllVitals(userId));
    }

    @GetMapping("/user/{userId}/type")
    public ResponseEntity<List<Vital>> getVitalsByType(
            @PathVariable Long userId,
            @RequestParam VitalType type) {

        return ResponseEntity.ok(vitalService.getVitalsByType(userId, type));
    }

    @GetMapping("/user/{userId}/latest")
    public ResponseEntity<Vital> getLatestVital(
            @PathVariable Long userId,
            @RequestParam VitalType type) {

        return ResponseEntity.ok(vitalService.getLatestVital(userId, type));
    }

    @GetMapping("/user/{userId}/between")
    public ResponseEntity<List<Vital>> getVitalsBetweenDates(
            @PathVariable Long userId,
            @RequestParam VitalType type,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime endDate) {

        return ResponseEntity.ok(
                vitalService.getVitalsBetweenDates(userId, type, startDate, endDate)
        );
    }

    @DeleteMapping("/user/{userId}/{vitalId}")
    public ResponseEntity<String> deleteVital(
            @PathVariable Long userId,
            @PathVariable Long vitalId) {

        vitalService.deleteVital(vitalId, userId);
        return ResponseEntity.ok("Vital deleted successfully");
    }
}
