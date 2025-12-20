package com.Tracker.Services.Impl;

import com.Tracker.Entity.Alert;
import com.Tracker.Entity.User;
import com.Tracker.Exception.AlertNotFoundException;
import com.Tracker.Exception.UserIdNotFoundException;
import com.Tracker.Repository.AlertRepository;
import com.Tracker.Repository.UserRepository;
import com.Tracker.Services.AlertService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AlertServiceImpl implements AlertService {

    @Autowired
    private AlertRepository alertRepository;

    @Autowired
    private UserRepository userRepository;


    @Override
    public Alert createAlert(Long userId, String message) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserIdNotFoundException("user with id not found " + userId));
        Alert alert = new Alert();
        alert.setMessage(message);
        alert.setTime(LocalDateTime.now());
        alert.setSent(false);
        alert.setUser(user);
        return alertRepository.save(alert);
    }

    @Override
    public List<Alert> getAllPendingAlerts() {
        return alertRepository.findBySentFalse();
    }

    @Override
    public void markAlertAsSent(Long alertId) {
        Alert alert = alertRepository.findById(alertId).orElseThrow(() -> new AlertNotFoundException(("Alert not found with id " + alertId)));
        alert.setSent(true);
        alertRepository.save(alert);
    }
}
