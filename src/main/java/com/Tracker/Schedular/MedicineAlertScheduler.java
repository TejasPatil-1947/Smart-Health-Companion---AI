package com.Tracker.Schedular;

import com.Tracker.Entity.Alert;
import com.Tracker.Entity.Medicine;
import com.Tracker.Repository.AlertRepository;
import com.Tracker.Repository.MedicineRepository;
import com.Tracker.Services.AlertService;
import com.Tracker.Services.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Component
public class MedicineAlertScheduler {

    @Autowired
    private MedicineRepository medicineRepository;


    @Autowired
    private AlertRepository alertRepository;

    @Autowired
    private EmailService emailService;

    @Scheduled(fixedRate = 60000)
    public void sendScheduledMedicineAlerts(){

        LocalDateTime now = LocalDateTime.now();

        LocalDateTime start =
                now.withSecond(0).withNano(0);

        LocalDateTime end =
                start.plusMinutes(1);

        List<Alert> alerts =
                alertRepository.findPendingAlertsBetween(start, end);

        for (Alert alert : alerts) {
            try {
                emailService.sendMail(
                        alert.getUser().getEmail(),
                        "Medicine Reminder",
                        alert.getMessage()
                );

                alert.setSent(true);
                alertRepository.save(alert);

                System.out.println("Email sent for alert: " + alert.getId());

            } catch (Exception e) {
                System.out.println("Failed alert id: " + alert.getId());
            }
    }

}
}
