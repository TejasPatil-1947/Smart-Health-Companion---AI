package com.Tracker.Controller;

import com.Tracker.Entity.WaterIntake;
import com.Tracker.Services.WaterIntakeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/waterIntake")
public class WaterIntakeController {

    @Autowired
    private WaterIntakeService waterIntakeService;

    @PostMapping("/update/user/{userId}")
    public ResponseEntity<WaterIntake> addOrUpdateWater(@PathVariable Long userId, @RequestParam int count){
        return new ResponseEntity<>(waterIntakeService.addOrUpdateWater(userId,count), HttpStatus.OK);
    }

    @GetMapping("/today/water/{userId}")
    public ResponseEntity<WaterIntake> getTodayWater(@PathVariable Long userId){
        return new ResponseEntity<>(waterIntakeService.getTodayWater(userId), HttpStatus.OK);
    }

    @GetMapping("/dates/user/{userId}")
    public ResponseEntity<List<WaterIntake>> getWaterBetweenDates(@PathVariable Long userId,
                                                                  @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
                                                                  @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate)
    {
        return new ResponseEntity<>(waterIntakeService.getWaterBetweenDates(userId,startDate,endDate),HttpStatus.OK);
    }

    @PostMapping("/reset/user/{userId}")
    public ResponseEntity<WaterIntake> resetTodayWater(@PathVariable Long userId){
        return new ResponseEntity<>(waterIntakeService.resetTodayWater(userId),HttpStatus.OK);
    }

}
