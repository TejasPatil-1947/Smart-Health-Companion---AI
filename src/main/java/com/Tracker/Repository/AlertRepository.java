package com.Tracker.Repository;

import com.Tracker.Entity.Alert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AlertRepository extends JpaRepository<Alert,Long> {
    List<Alert> findBySentFalse();

    List<Alert> findBySentFalseAndTime(LocalDateTime time);


    @Query("""
        SELECT a FROM Alert a
        WHERE a.sent = false
        AND a.time >= :start
        AND a.time < :end
    """)
    List<Alert> findPendingAlertsBetween(
            LocalDateTime start,
            LocalDateTime end
    );
}
