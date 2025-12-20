package com.Tracker.Controller;

import com.Tracker.Entity.Report;
import com.Tracker.Services.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/report")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Report>> getAllReportsOfUser(@PathVariable Long userId){
        return new ResponseEntity<>(reportService.findByUserId(userId), HttpStatus.OK);
    }
}
