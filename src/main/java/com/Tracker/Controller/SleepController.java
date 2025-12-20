package com.Tracker.Controller;

import com.Tracker.Entity.Sleep;
import com.Tracker.Services.SleepService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/sleep")
public class SleepController {

    @Autowired
    private SleepService sleepService;

    @PostMapping("/addOrUpdate/{userId}")
    public ResponseEntity<Sleep> addOrUpdateSleep(@PathVariable Long userId, @RequestParam int hours){
        return new ResponseEntity<>(sleepService.addOrUpdateSleep(userId,hours), HttpStatus.OK);
    }


    @GetMapping("/today/{userId}")
    public ResponseEntity<Sleep> getTodaySleep(@PathVariable Long userId){
        return new ResponseEntity<>(sleepService.getTodaySleep(userId), HttpStatus.OK);
    }

    @GetMapping("/all/{userId}")
    public ResponseEntity<List<Sleep>> getAllSleepsOfUser(@PathVariable Long userId){
        return new ResponseEntity<>(sleepService.getAllSleepsOfUser(userId), HttpStatus.OK);
    }

    @GetMapping("/dates/{userId}")
    public ResponseEntity<List<Sleep>> getSleepsBetweenDates(@PathVariable Long userId,
                                                             @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
                                                             @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate){
        return new ResponseEntity<>(sleepService.getSleepBetweenDates(userId,startDate,endDate), HttpStatus.OK);
    }




}
