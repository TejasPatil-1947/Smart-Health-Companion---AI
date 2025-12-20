package com.Tracker.Schedular;

import com.Tracker.Entity.User;
import com.Tracker.Repository.AlertRepository;
import com.Tracker.Repository.UserRepository;
import com.Tracker.Services.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;

import java.util.List;

public class WaterIntakeScheduler {

    @Autowired
    private AlertRepository alertRepository;

    @Autowired
    private EmailService emailService;

    @Autowired
    private UserRepository  userRepository;

    @Scheduled(cron = "0 0 8,10,12,14,16,18,20 * * *")
    public void sendWaterIntakeAlert(){
        List<User> allUsers = userRepository.findAll();
        for(User user: allUsers){
            emailService.sendMail(user.getEmail(),"Water Reminder","Time to drink water. Stay hydrated!");
        }
    }
}
