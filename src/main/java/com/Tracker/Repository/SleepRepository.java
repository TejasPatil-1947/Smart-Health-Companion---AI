package com.Tracker.Repository;

import com.Tracker.Entity.Sleep;
import com.Tracker.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface SleepRepository extends JpaRepository<Sleep,Long> {

    Optional<Sleep> findByUserAndDate(User user, LocalDate date);

    Optional<List<Sleep>> findByUserId(Long userId);

    Optional<List<Sleep>> findByUserAndDateBetween(User user,LocalDate startDate, LocalDate endDate);
}
