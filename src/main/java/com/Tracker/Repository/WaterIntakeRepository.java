package com.Tracker.Repository;

import com.Tracker.Entity.User;
import com.Tracker.Entity.WaterIntake;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface WaterIntakeRepository extends JpaRepository<WaterIntake,Long> {

    Optional<WaterIntake> findByUserAndDate(User user, LocalDate date);

    List<WaterIntake> findByUserAndDateBetween(User user, LocalDate startDate, LocalDate endDate);
}
