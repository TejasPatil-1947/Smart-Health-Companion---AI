package com.Tracker.Repository;

import com.Tracker.Entity.User;
import com.Tracker.Entity.Vital;
import com.Tracker.Entity.VitalType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface VitalRepository extends JpaRepository<Vital,Long> {

    List<Vital> findByUserId(Long userId);

    List<Vital> findByUserIdAndType(Long userId, VitalType type);

    Optional<Vital> findTopByUserIdAndTypeOrderByTimeDesc(
            Long userId,
            VitalType type
    );

    List<Vital> findByUserIdAndTypeAndTimeBetween(Long userId, VitalType type, LocalDateTime start,LocalDateTime end);

    List<Vital> findByUserAndType(User user,VitalType vitalType);

}
