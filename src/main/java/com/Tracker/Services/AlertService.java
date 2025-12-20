package com.Tracker.Services;

import com.Tracker.Entity.Alert;

import java.util.List;

public interface AlertService {

    Alert createAlert(Long userId, String message);

    List<Alert> getAllPendingAlerts();

    void markAlertAsSent(Long alertId);
}
